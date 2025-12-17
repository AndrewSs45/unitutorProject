package unitutor.service;

import unitutor.model.Availability;
import unitutor.model.Tutor;
import unitutor.model.Tutoring;
import unitutor.repository.AvailabilityRepository;
import unitutor.repository.TutorRepository;
import unitutor.repository.TutoringRepository;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;


public class TutoringAssignmentService {
    private TutorRepository tutorRepository;
    private AvailabilityRepository availabilityRepository;
    private TutoringRepository tutoringRepository;
    private SubjectService subjectService;

    public TutoringAssignmentService() {
        this.tutorRepository = new TutorRepository();
        this.availabilityRepository = new AvailabilityRepository();
        this.tutoringRepository = new TutoringRepository();
        this.subjectService = new SubjectService();
    }

    
    public Tutoring assignAvailableTutor(int studentId, int materiaId, 
                                          String preferredDayOfWeek, String preferredTime) {
        if (studentId <= 0 || materiaId <= 0) {
            System.err.println("Error: Invalid student or materia ID");
            return null;
        }

        if (preferredDayOfWeek == null || preferredDayOfWeek.trim().isEmpty()) {
            System.err.println("Error: Invalid day of week");
            return null;
        }

        try {
            
            List<Tutor> allTutors = tutorRepository.findAll();
            if (allTutors == null || allTutors.isEmpty()) {
                System.out.println("No tutors available");
                return null;
            }

            
            List<Tutor> tutorsWithMateria = allTutors.stream()
                    .filter(t -> t.getMateriaId() == materiaId)
                    .collect(Collectors.toList());

            if (tutorsWithMateria.isEmpty()) {
                System.out.println("No tutors available for this subject");
                return null;
            }

            
            String normalizedRequestedDay = normalizeDayName(preferredDayOfWeek);

            
            for (Tutor tutor : tutorsWithMateria) {
                Availability availability = findAvailableSlot(tutor.getId(), 
                        normalizedRequestedDay, preferredTime);
                
                if (availability != null) {
                    
                    LocalDate nextDate = getNextDateForDayOfWeek(normalizedRequestedDay);
                    
                    
                    Tutoring tutoring = new Tutoring(
                            studentId,
                            tutor.getId(),
                            materiaId,
                            "agendada",
                            nextDate.toString(),
                            preferredTime
                    );
                    
                    tutoringRepository.save(tutoring);
                    
                    System.out.println(" Tutoring assigned to tutor: " + tutor.getName());
                    System.out.println(" Scheduled for: " + nextDate + " at " + preferredTime);
                    return tutoring;
                }
            }

            System.out.println("No available tutors for the requested day and time");
            return null;

        } catch (Exception e) {
            System.err.println("Error in automatic assignment: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    
    private LocalDate getNextDateForDayOfWeek(String dayOfWeekName) {
        
        DayOfWeek targetDay = mapDayNameToDayOfWeek(dayOfWeekName);
        
        LocalDate today = LocalDate.now();
        LocalDate nextDate = today.plusDays(1);  
        
        
        while (!nextDate.getDayOfWeek().equals(targetDay)) {
            nextDate = nextDate.plusDays(1);
        }
        
        return nextDate;
    }

    
    private DayOfWeek mapDayNameToDayOfWeek(String dayName) {
        switch (dayName) {
            case "monday":
                return DayOfWeek.MONDAY;
            case "tuesday":
                return DayOfWeek.TUESDAY;
            case "wednesday":
                return DayOfWeek.WEDNESDAY;
            case "thursday":
                return DayOfWeek.THURSDAY;
            case "friday":
                return DayOfWeek.FRIDAY;
            case "saturday":
                return DayOfWeek.SATURDAY;
            case "sunday":
                return DayOfWeek.SUNDAY;
            default:
                throw new IllegalArgumentException("Invalid day of week: " + dayName);
        }
    }

    
    public Tutor findAvailableTutor(int studentId, int materiaId, 
                                     String dayOfWeek, String time) {
        try {
            List<Tutor> allTutors = tutorRepository.findAll();
            String normalizedDay = normalizeDayName(dayOfWeek);
            
            for (Tutor tutor : allTutors) {
                if (tutor.getMateriaId() == materiaId) {
                    Availability availability = findAvailableSlot(tutor.getId(), 
                            normalizedDay, time);
                    
                    if (availability != null) {
                        return tutor;
                    }
                }
            }
            
            return null;
        } catch (Exception e) {
            System.err.println("Error finding available tutor: " + e.getMessage());
            return null;
        }
    }

    
    private Availability findAvailableSlot(int tutorId, String dayOfWeek, String time) {
        try {
            List<Availability> availabilities = availabilityRepository
                    .findByTutorId(tutorId);
            
            if (availabilities == null || availabilities.isEmpty()) {
                return null;
            }
            String normalizedDay = normalizeDayName(dayOfWeek);

            for (Availability avail : availabilities) {
                String availDay = normalizeDayName(avail.getDia_semana());
                
                
                if (!availDay.equalsIgnoreCase(normalizedDay)) {
                    continue;
                }
                if (isTimeInRange(time, avail.getHora_inicio(), avail.getHora_fin())) {
                    return avail;
                }
            }

            return null;
        } catch (Exception e) {
            System.err.println("Error finding availability slot: " + e.getMessage());
            return null;
        }
    }

    
    private boolean isTimeInRange(String time, String startTime, String endTime) {
        try {
            int timeMinutes = timeToMinutes(time);
            int startMinutes = timeToMinutes(startTime);
            int endMinutes = timeToMinutes(endTime);

            return timeMinutes >= startMinutes && timeMinutes <= endMinutes;
        } catch (Exception e) {
            System.err.println("Error comparing times: " + e.getMessage());
            return false;
        }
    }

    
    private int timeToMinutes(String time) {
        String[] parts = time.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        return hours * 60 + minutes;
    }

    
    private String normalizeDayName(String day) {
        if (day == null) {
            return "";
        }

        String normalized = day.toLowerCase().trim();

        
        switch (normalized) {
            case "lunes":
                return "monday";
            case "martes":
                return "tuesday";
            case "miÃ©rcoles":
                return "wednesday";
            case "jueves":
                return "thursday";
            case "viernes":
                return "friday";
            case "sÃ¡bado":
                return "saturday";
            case "domingo":
                return "sunday";
            default:
                return normalized;
        }
    }
}

