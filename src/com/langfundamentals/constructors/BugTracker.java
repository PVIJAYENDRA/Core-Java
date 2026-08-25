package com.langfundamentals.constructors;


class BugTracker {
    
    int bugId;
    String applicationName;
    String bugTitle;
    String severity;
    String priority;
    String status;
    String assignedDeveloper;

    public int getBugId() {
        return bugId;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public String getBugTitle() {
        return bugTitle;
    }

    public String getSeverity() {
        return severity;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public String getAssignedDeveloper() {
        return assignedDeveloper;
    }

    // Method to update current bug status
    public void updateStatus(String newStatus) {
        status = newStatus;
    }

    // Method to assign a developer and change status
    public void assignToDeveloper(int id, String developerName) {
        if (bugId == id) {
            assignedDeveloper = developerName;
            updateStatus("In Development");
        }
    }

    // Method to display summary using getter methods
    public void displayBugSummary() {
        System.out.println("Bug ID: " + getBugId());
        System.out.println("Application Name: " + getApplicationName());
        System.out.println("Bug Title: " + getBugTitle());
        System.out.println("Severity: " + getSeverity());
        System.out.println("Priority: " + getPriority());
        System.out.println("Status: " + getStatus());
        System.out.println("Assigned Developer: " + getAssignedDeveloper());
    }

    public static void main(String[] args) {

        BugTracker bug = new BugTracker();

        bug.bugId = 5001;
        bug.applicationName = "Banking Portal";
        bug.bugTitle = "Transaction receipt not generating";
        bug.severity = "High";
        bug.priority = "Medium";
        bug.status = "Open";
        bug.assignedDeveloper = "Not Assigned";

        // Display initial summary
        System.out.println("--- Initial Bug Details ---");
        bug.displayBugSummary();

        bug.assignToDeveloper(5001, "Rahul Sharma");

        // Display updated summary
        System.out.println("\n--- Updated Bug Details ---");
        bug.displayBugSummary();
    }
}
