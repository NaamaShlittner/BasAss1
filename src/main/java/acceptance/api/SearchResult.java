package acceptance.api;

import java.util.List;

public record SearchResult(boolean success, List<String> groupedBySalaryRanges, String message) { }
