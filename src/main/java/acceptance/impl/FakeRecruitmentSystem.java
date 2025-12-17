package acceptance.impl;

import acceptance.api.*;

import java.util.ArrayList;
import java.util.List;

public class FakeRecruitmentSystem implements RecruitmentSystem {

    @Override
    public PublishResult publishJobAd(String companyUser, String title, String description, String category) {
        // Minimal behavior: just enough to let tests run without assuming real implementation.
        if (title == null || title.isBlank() || description == null || description.isBlank()) {
            return new PublishResult(false, "Missing required fields");
        }
        if (containsMaliciousInput(title) || containsMaliciousInput(description) || containsMaliciousInput(category)) {
            return new PublishResult(false, "Blocked malicious input");
        }
        return new PublishResult(true, "Published");
    }

    @Override
    public SearchResult searchJobs(JobSearchCriteria criteria) {
        // Minimal behavior: enough to support tests about grouping & safety.
        if (criteria == null) {
            return new SearchResult(false, List.of(), "Invalid criteria");
        }
        if (containsMaliciousInput(criteria.salaryRange())
                || containsMaliciousInput(criteria.jobType())
                || containsMaliciousInput(criteria.education())
                || containsMaliciousInput(criteria.jobScope())
                || containsMaliciousInput(criteria.region())
                || containsMaliciousInput(criteria.role())
                || containsMaliciousInput(criteria.fieldOfOccupation())) {
            return new SearchResult(false, List.of(), "Invalid or unsafe input");
        }

        // If salaryRange says "NO_MATCH" (a dataset category), simulate no results.
        if ("NO_MATCH".equalsIgnoreCase(criteria.salaryRange())) {
            return new SearchResult(true, List.of(), "No results found");
        }

        // Otherwise return a grouped result (high-level, not real ads)
        List<String> groups = new ArrayList<>();
        groups.add("LOW");
        groups.add("MID");
        groups.add("HIGH");
        return new SearchResult(true, groups, "Results grouped by salary range");
    }

    private boolean containsMaliciousInput(String s) {
        if (s == null) return false;
        String x = s.toLowerCase();
        return x.contains("<script") || x.contains("drop table") || x.contains("';") || x.contains("--");
    }
}
