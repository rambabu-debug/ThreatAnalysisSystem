package todo.tutorials.model;

public record ReportSection(String title, String body, String referenceLabel, String referenceUrl) {

	public ReportSection(String title, String body) {
		this(title, body, null, null);
	}
}

