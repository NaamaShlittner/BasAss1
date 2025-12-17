package acceptance.api;

import java.util.List;

public interface RecruitmentSystem {
    // Story 1: Publish job ad
    PublishResult publishJobAd(String companyUser, String title, String description, String category);

    // Story 2: Search jobs grouped by salary range
    SearchResult searchJobs(JobSearchCriteria criteria);
}
