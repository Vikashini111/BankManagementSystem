package project.org;

public class Project {
	private int projectId;
    private String projectName;
    private String clientName;

    public Project(int projectId, String projectName, String clientName) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.clientName = clientName;
    }

    public int getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public String getClientName() {
        return clientName;
    }

    @Override
    public String toString() {
        return "Project [projectId=" + projectId +
               ", projectName=" + projectName +
               ", clientName=" + clientName + "]";
    }
}
