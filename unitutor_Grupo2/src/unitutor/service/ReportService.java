package unitutor.service;

import unitutor.model.Tutoring;
import java.util.List;


public class ReportService {

    
    public static String generateTutoringReport(List<Tutoring> tutorings) {
        StringBuilder report = new StringBuilder();
        report.append("\nâ•”â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•—\n");
        report.append("â•‘  TUTORING SESSIONS REPORT                              â•‘\n");
        report.append("â• â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•£\n");

        if (tutorings == null || tutorings.isEmpty()) {
            report.append("â•‘  No tutoring sessions found                             â•‘\n");
            report.append("â•šâ•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•\n");
            return report.toString();
        }

        int totalCount = 0;
        int agendadaCount = 0;
        int concluidaCount = 0;
        int canceladaCount = 0;

        for (Tutoring t : tutorings) {
            totalCount++;
            String estado = t.getStatus();
            if ("agendada".equalsIgnoreCase(estado)) agendadaCount++;
            else if ("concluida".equalsIgnoreCase(estado) || "completed".equalsIgnoreCase(estado)) concluidaCount++;
            else if ("cancelada".equalsIgnoreCase(estado) || "cancelled".equalsIgnoreCase(estado)) canceladaCount++;

            report.append(String.format(
                "â•‘  ID: %-3d | Date: %-10s | Time: %-5s | Status: %-10s â•‘\n",
                t.getId(), t.getFecha(), t.getHora(), estado
            ));
        }

        report.append("â• â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•£\n");
        report.append(String.format("â•‘  SUMMARY: Total: %d | Scheduled: %d | Completed: %d | Canceled: %d  â•‘\n",
            totalCount, agendadaCount, concluidaCount, canceladaCount));
        if (totalCount > 0) {
            double completionRate = (concluidaCount * 100.0 / totalCount);
            report.append(String.format("â•‘  Completion Rate: %.1f%%                                      â•‘\n", completionRate));
        }
        report.append("â•šâ•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•\n");

        return report.toString();
    }

    
    public static String generateClientDashboard(int totalSessions, int completedSessions) {
        StringBuilder dashboard = new StringBuilder();
        dashboard.append("\nâ•”â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•—\n");
        dashboard.append("â•‘  MY TUTORING DASHBOARD                                 â•‘\n");
        dashboard.append("â• â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•£\n");
        dashboard.append(String.format("â•‘  Total Sessions: %-46d â•‘\n", totalSessions));
        dashboard.append(String.format("â•‘  Completed Sessions: %-40d â•‘\n", completedSessions));
        if (totalSessions > 0) {
            double rate = (completedSessions * 100.0 / totalSessions);
            dashboard.append(String.format("â•‘  Completion Rate: %.1f%%                                      â•‘\n", rate));
        }
        dashboard.append("â•šâ•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•â•\n");
        return dashboard.toString();
    }
}


