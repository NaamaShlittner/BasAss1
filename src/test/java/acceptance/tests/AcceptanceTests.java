package test.java.acceptance.tests;

import acceptance.api.*;
import acceptance.impl.FakeRecruitmentSystem;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class AcceptanceTests {
    // Test Data Constants
    private static final String COMPANY_USER = "companyUser";
    private static final String VALID_TITLE = "Valid title";
    private static final String VALID_DESCRIPTION = "Valid description";
    private static final String VALID_CATEGORY = "Valid category";
    private static final String EMPTY_DESCRIPTION = "";
    
    // Search Criteria Constants
    private static final String ANY_MATCH = "ANY_MATCH";
    private static final String NO_MATCH = "NO_MATCH";
    private static final String SPORTS_CATEGORY = "Sports";
    private static final String MEDICINE_CATEGORY = "Medicine";
    private static final String BSC_DEGREE = "BSc";
    private static final String MD_DEGREE = "MD";
    private static final String FULL_TIME = "Full-time";
    private static final String PART_TIME = "Part-time";
    private static final String CENTER_LOCATION = "Center";
    private static final String NORTH_LOCATION = "North";
    private static final String COACH_POSITION = "Coach";
    private static final String DOCTOR_POSITION = "Doctor";
    
    // Assertion Messages
    private static final String MISSING_KEYWORD = "missing";
    private static final String NO_RESULTS_KEYWORD = "no results";
    
    private RecruitmentSystem system;

    @BeforeEach
    void setUp() {
        system = new FakeRecruitmentSystem();
    }

    @Test
    void publishJobAd_happyPath_publishedSuccessfully() {
        PublishResult result = system.publishJobAd(
                COMPANY_USER,
                VALID_TITLE,
                VALID_DESCRIPTION,
                VALID_CATEGORY
        );

        assertTrue(result.published(), "Expected ad to be published");
        assertNotNull(result.message());
    }

    @Test
    void publishJobAd_sadPath_missingRequiredFields_notPublished() {
        PublishResult result = system.publishJobAd(
                COMPANY_USER,
                VALID_TITLE,
                EMPTY_DESCRIPTION,
                VALID_CATEGORY
        );

        assertFalse(result.published(), "Expected ad NOT to be published");
        assertTrue(result.message().toLowerCase().contains(MISSING_KEYWORD));
    }

    @Test
    void searchJobs_happyPath_resultsGroupedBySalary() {
        JobSearchCriteria criteria = new JobSearchCriteria(
                ANY_MATCH, SPORTS_CATEGORY, BSC_DEGREE, FULL_TIME, CENTER_LOCATION, COACH_POSITION, SPORTS_CATEGORY
        );

        SearchResult result = system.searchJobs(criteria);

        assertTrue(result.success(), "Expected search to succeed");
        assertNotNull(result.groupedBySalaryRanges());
        assertFalse(result.groupedBySalaryRanges().isEmpty(), "Expected some salary groups");
    }

    @Test
    void searchJobs_sadPath_noMatches_informsUser() {
        JobSearchCriteria criteria = new JobSearchCriteria(
                NO_MATCH, MEDICINE_CATEGORY, MD_DEGREE, PART_TIME, NORTH_LOCATION, DOCTOR_POSITION, MEDICINE_CATEGORY
        );

        SearchResult result = system.searchJobs(criteria);

        assertTrue(result.success(), "Search should succeed but return empty");
        assertTrue(result.groupedBySalaryRanges().isEmpty(), "Expected no groups when no matches");
        assertTrue(result.message().toLowerCase().contains(NO_RESULTS_KEYWORD));
    }
}
