package acceptance.api;

public record JobSearchCriteria(
        String salaryRange,
        String jobType,
        String education,
        String jobScope,
        String region,
        String role,
        String fieldOfOccupation
) { }
