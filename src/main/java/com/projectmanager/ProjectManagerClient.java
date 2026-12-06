/***
 * ProjectManager API for Java
 *
 * (c) 2023-2026 ProjectManager.com, Inc.
 *
 * For the full copyright and license information, please view the LICENSE
 * file that was distributed with this source code.
 *
 * @author     ProjectManager.com <support@projectmanager.com>
 *             
 * @copyright  2023-2026 ProjectManager.com, Inc.
 * @version    2026.166.324
 * @link       https://github.com/projectmgr/projectmanager-sdk-java
 */


package com.projectmanager;

import com.projectmanager.clients.ApiKeyClient;
import com.projectmanager.clients.ChangesetClient;
import com.projectmanager.clients.CountryClient;
import com.projectmanager.clients.DiscussionClient;
import com.projectmanager.clients.FileClient;
import com.projectmanager.clients.HolidaysClient;
import com.projectmanager.clients.HomeFileClient;
import com.projectmanager.clients.HourlyRateClient;
import com.projectmanager.clients.HourlyRatePeriodClient;
import com.projectmanager.clients.IntegrationClient;
import com.projectmanager.clients.IntegrationCategoryClient;
import com.projectmanager.clients.IntegrationProviderClient;
import com.projectmanager.clients.LicenseClient;
import com.projectmanager.clients.MeClient;
import com.projectmanager.clients.MeetingRecurrencyClient;
import com.projectmanager.clients.MeetingsClient;
import com.projectmanager.clients.MeetingTagClient;
import com.projectmanager.clients.MeetingTodosClient;
import com.projectmanager.clients.NotificationClient;
import com.projectmanager.clients.NptClient;
import com.projectmanager.clients.NptDiscussionClient;
import com.projectmanager.clients.NptFilesClient;
import com.projectmanager.clients.NptRecurrencyClient;
import com.projectmanager.clients.NptStatusClient;
import com.projectmanager.clients.NptTagClient;
import com.projectmanager.clients.NptTodosClient;
import com.projectmanager.clients.ProjectClient;
import com.projectmanager.clients.ProjectChargeCodeClient;
import com.projectmanager.clients.ProjectCostClient;
import com.projectmanager.clients.ProjectCostCategoryClient;
import com.projectmanager.clients.ProjectCostCommentClient;
import com.projectmanager.clients.ProjectCostFileClient;
import com.projectmanager.clients.ProjectCostHistoryClient;
import com.projectmanager.clients.ProjectCostTagClient;
import com.projectmanager.clients.ProjectCostUnitClient;
import com.projectmanager.clients.ProjectCustomerClient;
import com.projectmanager.clients.ProjectFieldClient;
import com.projectmanager.clients.ProjectFileClient;
import com.projectmanager.clients.ProjectFolderClient;
import com.projectmanager.clients.ProjectMembersClient;
import com.projectmanager.clients.ProjectPriorityClient;
import com.projectmanager.clients.ProjectStatusClient;
import com.projectmanager.clients.ProjectTemplateClient;
import com.projectmanager.clients.ProjectVersionClient;
import com.projectmanager.clients.ResourceClient;
import com.projectmanager.clients.ResourceSkillClient;
import com.projectmanager.clients.ResourceTeamClient;
import com.projectmanager.clients.RiskClient;
import com.projectmanager.clients.RiskFileClient;
import com.projectmanager.clients.RiskTagClient;
import com.projectmanager.clients.SecurityClient;
import com.projectmanager.clients.TagClient;
import com.projectmanager.clients.TaskClient;
import com.projectmanager.clients.TaskAssigneeClient;
import com.projectmanager.clients.TaskFieldClient;
import com.projectmanager.clients.TaskFileClient;
import com.projectmanager.clients.TaskLinkClient;
import com.projectmanager.clients.TaskMetadataClient;
import com.projectmanager.clients.TaskRecurrencyClient;
import com.projectmanager.clients.TaskStatusClient;
import com.projectmanager.clients.TaskTagClient;
import com.projectmanager.clients.TaskTodoClient;
import com.projectmanager.clients.TeamsClient;
import com.projectmanager.clients.TimesheetClient;
import com.projectmanager.clients.UserRoleClient;
import com.projectmanager.clients.WorkloadClient;
import com.projectmanager.clients.WorkSpaceClient;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * A client object that can be used to work with the API
 */
public class ProjectManagerClient {
    private String serverUri;
    private String bearerToken;
    private String appName;

    private ApiKeyClient apiKey;
    private ChangesetClient changeset;
    private CountryClient country;
    private DiscussionClient discussion;
    private FileClient file;
    private HolidaysClient holidays;
    private HomeFileClient homeFile;
    private HourlyRateClient hourlyRate;
    private HourlyRatePeriodClient hourlyRatePeriod;
    private IntegrationClient integration;
    private IntegrationCategoryClient integrationCategory;
    private IntegrationProviderClient integrationProvider;
    private LicenseClient license;
    private MeClient me;
    private MeetingRecurrencyClient meetingRecurrency;
    private MeetingsClient meetings;
    private MeetingTagClient meetingTag;
    private MeetingTodosClient meetingTodos;
    private NotificationClient notification;
    private NptClient npt;
    private NptDiscussionClient nptDiscussion;
    private NptFilesClient nptFiles;
    private NptRecurrencyClient nptRecurrency;
    private NptStatusClient nptStatus;
    private NptTagClient nptTag;
    private NptTodosClient nptTodos;
    private ProjectClient project;
    private ProjectChargeCodeClient projectChargeCode;
    private ProjectCostClient projectCost;
    private ProjectCostCategoryClient projectCostCategory;
    private ProjectCostCommentClient projectCostComment;
    private ProjectCostFileClient projectCostFile;
    private ProjectCostHistoryClient projectCostHistory;
    private ProjectCostTagClient projectCostTag;
    private ProjectCostUnitClient projectCostUnit;
    private ProjectCustomerClient projectCustomer;
    private ProjectFieldClient projectField;
    private ProjectFileClient projectFile;
    private ProjectFolderClient projectFolder;
    private ProjectMembersClient projectMembers;
    private ProjectPriorityClient projectPriority;
    private ProjectStatusClient projectStatus;
    private ProjectTemplateClient projectTemplate;
    private ProjectVersionClient projectVersion;
    private ResourceClient resource;
    private ResourceSkillClient resourceSkill;
    private ResourceTeamClient resourceTeam;
    private RiskClient risk;
    private RiskFileClient riskFile;
    private RiskTagClient riskTag;
    private SecurityClient security;
    private TagClient tag;
    private TaskClient task;
    private TaskAssigneeClient taskAssignee;
    private TaskFieldClient taskField;
    private TaskFileClient taskFile;
    private TaskLinkClient taskLink;
    private TaskMetadataClient taskMetadata;
    private TaskRecurrencyClient taskRecurrency;
    private TaskStatusClient taskStatus;
    private TaskTagClient taskTag;
    private TaskTodoClient taskTodo;
    private TeamsClient teams;
    private TimesheetClient timesheet;
    private UserRoleClient userRole;
    private WorkloadClient workload;
    private WorkSpaceClient workSpace;

    private ProjectManagerClient(@NotNull String serverUri)
    {
        this.serverUri = serverUri;

        this.apiKey = new ApiKeyClient(this);
        this.changeset = new ChangesetClient(this);
        this.country = new CountryClient(this);
        this.discussion = new DiscussionClient(this);
        this.file = new FileClient(this);
        this.holidays = new HolidaysClient(this);
        this.homeFile = new HomeFileClient(this);
        this.hourlyRate = new HourlyRateClient(this);
        this.hourlyRatePeriod = new HourlyRatePeriodClient(this);
        this.integration = new IntegrationClient(this);
        this.integrationCategory = new IntegrationCategoryClient(this);
        this.integrationProvider = new IntegrationProviderClient(this);
        this.license = new LicenseClient(this);
        this.me = new MeClient(this);
        this.meetingRecurrency = new MeetingRecurrencyClient(this);
        this.meetings = new MeetingsClient(this);
        this.meetingTag = new MeetingTagClient(this);
        this.meetingTodos = new MeetingTodosClient(this);
        this.notification = new NotificationClient(this);
        this.npt = new NptClient(this);
        this.nptDiscussion = new NptDiscussionClient(this);
        this.nptFiles = new NptFilesClient(this);
        this.nptRecurrency = new NptRecurrencyClient(this);
        this.nptStatus = new NptStatusClient(this);
        this.nptTag = new NptTagClient(this);
        this.nptTodos = new NptTodosClient(this);
        this.project = new ProjectClient(this);
        this.projectChargeCode = new ProjectChargeCodeClient(this);
        this.projectCost = new ProjectCostClient(this);
        this.projectCostCategory = new ProjectCostCategoryClient(this);
        this.projectCostComment = new ProjectCostCommentClient(this);
        this.projectCostFile = new ProjectCostFileClient(this);
        this.projectCostHistory = new ProjectCostHistoryClient(this);
        this.projectCostTag = new ProjectCostTagClient(this);
        this.projectCostUnit = new ProjectCostUnitClient(this);
        this.projectCustomer = new ProjectCustomerClient(this);
        this.projectField = new ProjectFieldClient(this);
        this.projectFile = new ProjectFileClient(this);
        this.projectFolder = new ProjectFolderClient(this);
        this.projectMembers = new ProjectMembersClient(this);
        this.projectPriority = new ProjectPriorityClient(this);
        this.projectStatus = new ProjectStatusClient(this);
        this.projectTemplate = new ProjectTemplateClient(this);
        this.projectVersion = new ProjectVersionClient(this);
        this.resource = new ResourceClient(this);
        this.resourceSkill = new ResourceSkillClient(this);
        this.resourceTeam = new ResourceTeamClient(this);
        this.risk = new RiskClient(this);
        this.riskFile = new RiskFileClient(this);
        this.riskTag = new RiskTagClient(this);
        this.security = new SecurityClient(this);
        this.tag = new TagClient(this);
        this.task = new TaskClient(this);
        this.taskAssignee = new TaskAssigneeClient(this);
        this.taskField = new TaskFieldClient(this);
        this.taskFile = new TaskFileClient(this);
        this.taskLink = new TaskLinkClient(this);
        this.taskMetadata = new TaskMetadataClient(this);
        this.taskRecurrency = new TaskRecurrencyClient(this);
        this.taskStatus = new TaskStatusClient(this);
        this.taskTag = new TaskTagClient(this);
        this.taskTodo = new TaskTodoClient(this);
        this.teams = new TeamsClient(this);
        this.timesheet = new TimesheetClient(this);
        this.userRole = new UserRoleClient(this);
        this.workload = new WorkloadClient(this);
        this.workSpace = new WorkSpaceClient(this);
    }

    /**
     * A collection of API methods relating to ApiKey
     *
     * @return A collection containing the {@link com.projectmanager.clients.ApiKeyClient client} methods in the API.
     */
    public @NotNull ApiKeyClient getApiKeyClient() { return this.apiKey; }
    /**
     * A collection of API methods relating to Changeset
     *
     * @return A collection containing the {@link com.projectmanager.clients.ChangesetClient client} methods in the API.
     */
    public @NotNull ChangesetClient getChangesetClient() { return this.changeset; }
    /**
     * A collection of API methods relating to Country
     *
     * @return A collection containing the {@link com.projectmanager.clients.CountryClient client} methods in the API.
     */
    public @NotNull CountryClient getCountryClient() { return this.country; }
    /**
     * A collection of API methods relating to Discussion
     *
     * @return A collection containing the {@link com.projectmanager.clients.DiscussionClient client} methods in the API.
     */
    public @NotNull DiscussionClient getDiscussionClient() { return this.discussion; }
    /**
     * A collection of API methods relating to File
     *
     * @return A collection containing the {@link com.projectmanager.clients.FileClient client} methods in the API.
     */
    public @NotNull FileClient getFileClient() { return this.file; }
    /**
     * A collection of API methods relating to Holidays
     *
     * @return A collection containing the {@link com.projectmanager.clients.HolidaysClient client} methods in the API.
     */
    public @NotNull HolidaysClient getHolidaysClient() { return this.holidays; }
    /**
     * A collection of API methods relating to HomeFile
     *
     * @return A collection containing the {@link com.projectmanager.clients.HomeFileClient client} methods in the API.
     */
    public @NotNull HomeFileClient getHomeFileClient() { return this.homeFile; }
    /**
     * A collection of API methods relating to HourlyRate
     *
     * @return A collection containing the {@link com.projectmanager.clients.HourlyRateClient client} methods in the API.
     */
    public @NotNull HourlyRateClient getHourlyRateClient() { return this.hourlyRate; }
    /**
     * A collection of API methods relating to HourlyRatePeriod
     *
     * @return A collection containing the {@link com.projectmanager.clients.HourlyRatePeriodClient client} methods in the API.
     */
    public @NotNull HourlyRatePeriodClient getHourlyRatePeriodClient() { return this.hourlyRatePeriod; }
    /**
     * A collection of API methods relating to Integration
     *
     * @return A collection containing the {@link com.projectmanager.clients.IntegrationClient client} methods in the API.
     */
    public @NotNull IntegrationClient getIntegrationClient() { return this.integration; }
    /**
     * A collection of API methods relating to IntegrationCategory
     *
     * @return A collection containing the {@link com.projectmanager.clients.IntegrationCategoryClient client} methods in the API.
     */
    public @NotNull IntegrationCategoryClient getIntegrationCategoryClient() { return this.integrationCategory; }
    /**
     * A collection of API methods relating to IntegrationProvider
     *
     * @return A collection containing the {@link com.projectmanager.clients.IntegrationProviderClient client} methods in the API.
     */
    public @NotNull IntegrationProviderClient getIntegrationProviderClient() { return this.integrationProvider; }
    /**
     * A collection of API methods relating to License
     *
     * @return A collection containing the {@link com.projectmanager.clients.LicenseClient client} methods in the API.
     */
    public @NotNull LicenseClient getLicenseClient() { return this.license; }
    /**
     * A collection of API methods relating to Me
     *
     * @return A collection containing the {@link com.projectmanager.clients.MeClient client} methods in the API.
     */
    public @NotNull MeClient getMeClient() { return this.me; }
    /**
     * A collection of API methods relating to MeetingRecurrency
     *
     * @return A collection containing the {@link com.projectmanager.clients.MeetingRecurrencyClient client} methods in the API.
     */
    public @NotNull MeetingRecurrencyClient getMeetingRecurrencyClient() { return this.meetingRecurrency; }
    /**
     * A collection of API methods relating to Meetings
     *
     * @return A collection containing the {@link com.projectmanager.clients.MeetingsClient client} methods in the API.
     */
    public @NotNull MeetingsClient getMeetingsClient() { return this.meetings; }
    /**
     * A collection of API methods relating to MeetingTag
     *
     * @return A collection containing the {@link com.projectmanager.clients.MeetingTagClient client} methods in the API.
     */
    public @NotNull MeetingTagClient getMeetingTagClient() { return this.meetingTag; }
    /**
     * A collection of API methods relating to MeetingTodos
     *
     * @return A collection containing the {@link com.projectmanager.clients.MeetingTodosClient client} methods in the API.
     */
    public @NotNull MeetingTodosClient getMeetingTodosClient() { return this.meetingTodos; }
    /**
     * A collection of API methods relating to Notification
     *
     * @return A collection containing the {@link com.projectmanager.clients.NotificationClient client} methods in the API.
     */
    public @NotNull NotificationClient getNotificationClient() { return this.notification; }
    /**
     * A collection of API methods relating to Npt
     *
     * @return A collection containing the {@link com.projectmanager.clients.NptClient client} methods in the API.
     */
    public @NotNull NptClient getNptClient() { return this.npt; }
    /**
     * A collection of API methods relating to NptDiscussion
     *
     * @return A collection containing the {@link com.projectmanager.clients.NptDiscussionClient client} methods in the API.
     */
    public @NotNull NptDiscussionClient getNptDiscussionClient() { return this.nptDiscussion; }
    /**
     * A collection of API methods relating to NptFiles
     *
     * @return A collection containing the {@link com.projectmanager.clients.NptFilesClient client} methods in the API.
     */
    public @NotNull NptFilesClient getNptFilesClient() { return this.nptFiles; }
    /**
     * A collection of API methods relating to NptRecurrency
     *
     * @return A collection containing the {@link com.projectmanager.clients.NptRecurrencyClient client} methods in the API.
     */
    public @NotNull NptRecurrencyClient getNptRecurrencyClient() { return this.nptRecurrency; }
    /**
     * A collection of API methods relating to NptStatus
     *
     * @return A collection containing the {@link com.projectmanager.clients.NptStatusClient client} methods in the API.
     */
    public @NotNull NptStatusClient getNptStatusClient() { return this.nptStatus; }
    /**
     * A collection of API methods relating to NptTag
     *
     * @return A collection containing the {@link com.projectmanager.clients.NptTagClient client} methods in the API.
     */
    public @NotNull NptTagClient getNptTagClient() { return this.nptTag; }
    /**
     * A collection of API methods relating to NptTodos
     *
     * @return A collection containing the {@link com.projectmanager.clients.NptTodosClient client} methods in the API.
     */
    public @NotNull NptTodosClient getNptTodosClient() { return this.nptTodos; }
    /**
     * A collection of API methods relating to Project
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectClient client} methods in the API.
     */
    public @NotNull ProjectClient getProjectClient() { return this.project; }
    /**
     * A collection of API methods relating to ProjectChargeCode
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectChargeCodeClient client} methods in the API.
     */
    public @NotNull ProjectChargeCodeClient getProjectChargeCodeClient() { return this.projectChargeCode; }
    /**
     * A collection of API methods relating to ProjectCost
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectCostClient client} methods in the API.
     */
    public @NotNull ProjectCostClient getProjectCostClient() { return this.projectCost; }
    /**
     * A collection of API methods relating to ProjectCostCategory
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectCostCategoryClient client} methods in the API.
     */
    public @NotNull ProjectCostCategoryClient getProjectCostCategoryClient() { return this.projectCostCategory; }
    /**
     * A collection of API methods relating to ProjectCostComment
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectCostCommentClient client} methods in the API.
     */
    public @NotNull ProjectCostCommentClient getProjectCostCommentClient() { return this.projectCostComment; }
    /**
     * A collection of API methods relating to ProjectCostFile
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectCostFileClient client} methods in the API.
     */
    public @NotNull ProjectCostFileClient getProjectCostFileClient() { return this.projectCostFile; }
    /**
     * A collection of API methods relating to ProjectCostHistory
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectCostHistoryClient client} methods in the API.
     */
    public @NotNull ProjectCostHistoryClient getProjectCostHistoryClient() { return this.projectCostHistory; }
    /**
     * A collection of API methods relating to ProjectCostTag
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectCostTagClient client} methods in the API.
     */
    public @NotNull ProjectCostTagClient getProjectCostTagClient() { return this.projectCostTag; }
    /**
     * A collection of API methods relating to ProjectCostUnit
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectCostUnitClient client} methods in the API.
     */
    public @NotNull ProjectCostUnitClient getProjectCostUnitClient() { return this.projectCostUnit; }
    /**
     * A collection of API methods relating to ProjectCustomer
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectCustomerClient client} methods in the API.
     */
    public @NotNull ProjectCustomerClient getProjectCustomerClient() { return this.projectCustomer; }
    /**
     * A collection of API methods relating to ProjectField
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectFieldClient client} methods in the API.
     */
    public @NotNull ProjectFieldClient getProjectFieldClient() { return this.projectField; }
    /**
     * A collection of API methods relating to ProjectFile
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectFileClient client} methods in the API.
     */
    public @NotNull ProjectFileClient getProjectFileClient() { return this.projectFile; }
    /**
     * A collection of API methods relating to ProjectFolder
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectFolderClient client} methods in the API.
     */
    public @NotNull ProjectFolderClient getProjectFolderClient() { return this.projectFolder; }
    /**
     * A collection of API methods relating to ProjectMembers
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectMembersClient client} methods in the API.
     */
    public @NotNull ProjectMembersClient getProjectMembersClient() { return this.projectMembers; }
    /**
     * A collection of API methods relating to ProjectPriority
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectPriorityClient client} methods in the API.
     */
    public @NotNull ProjectPriorityClient getProjectPriorityClient() { return this.projectPriority; }
    /**
     * A collection of API methods relating to ProjectStatus
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectStatusClient client} methods in the API.
     */
    public @NotNull ProjectStatusClient getProjectStatusClient() { return this.projectStatus; }
    /**
     * A collection of API methods relating to ProjectTemplate
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectTemplateClient client} methods in the API.
     */
    public @NotNull ProjectTemplateClient getProjectTemplateClient() { return this.projectTemplate; }
    /**
     * A collection of API methods relating to ProjectVersion
     *
     * @return A collection containing the {@link com.projectmanager.clients.ProjectVersionClient client} methods in the API.
     */
    public @NotNull ProjectVersionClient getProjectVersionClient() { return this.projectVersion; }
    /**
     * A collection of API methods relating to Resource
     *
     * @return A collection containing the {@link com.projectmanager.clients.ResourceClient client} methods in the API.
     */
    public @NotNull ResourceClient getResourceClient() { return this.resource; }
    /**
     * A collection of API methods relating to ResourceSkill
     *
     * @return A collection containing the {@link com.projectmanager.clients.ResourceSkillClient client} methods in the API.
     */
    public @NotNull ResourceSkillClient getResourceSkillClient() { return this.resourceSkill; }
    /**
     * A collection of API methods relating to ResourceTeam
     *
     * @return A collection containing the {@link com.projectmanager.clients.ResourceTeamClient client} methods in the API.
     */
    public @NotNull ResourceTeamClient getResourceTeamClient() { return this.resourceTeam; }
    /**
     * A collection of API methods relating to Risk
     *
     * @return A collection containing the {@link com.projectmanager.clients.RiskClient client} methods in the API.
     */
    public @NotNull RiskClient getRiskClient() { return this.risk; }
    /**
     * A collection of API methods relating to RiskFile
     *
     * @return A collection containing the {@link com.projectmanager.clients.RiskFileClient client} methods in the API.
     */
    public @NotNull RiskFileClient getRiskFileClient() { return this.riskFile; }
    /**
     * A collection of API methods relating to RiskTag
     *
     * @return A collection containing the {@link com.projectmanager.clients.RiskTagClient client} methods in the API.
     */
    public @NotNull RiskTagClient getRiskTagClient() { return this.riskTag; }
    /**
     * A collection of API methods relating to Security
     *
     * @return A collection containing the {@link com.projectmanager.clients.SecurityClient client} methods in the API.
     */
    public @NotNull SecurityClient getSecurityClient() { return this.security; }
    /**
     * A collection of API methods relating to Tag
     *
     * @return A collection containing the {@link com.projectmanager.clients.TagClient client} methods in the API.
     */
    public @NotNull TagClient getTagClient() { return this.tag; }
    /**
     * A collection of API methods relating to Task
     *
     * @return A collection containing the {@link com.projectmanager.clients.TaskClient client} methods in the API.
     */
    public @NotNull TaskClient getTaskClient() { return this.task; }
    /**
     * A collection of API methods relating to TaskAssignee
     *
     * @return A collection containing the {@link com.projectmanager.clients.TaskAssigneeClient client} methods in the API.
     */
    public @NotNull TaskAssigneeClient getTaskAssigneeClient() { return this.taskAssignee; }
    /**
     * A collection of API methods relating to TaskField
     *
     * @return A collection containing the {@link com.projectmanager.clients.TaskFieldClient client} methods in the API.
     */
    public @NotNull TaskFieldClient getTaskFieldClient() { return this.taskField; }
    /**
     * A collection of API methods relating to TaskFile
     *
     * @return A collection containing the {@link com.projectmanager.clients.TaskFileClient client} methods in the API.
     */
    public @NotNull TaskFileClient getTaskFileClient() { return this.taskFile; }
    /**
     * A collection of API methods relating to TaskLink
     *
     * @return A collection containing the {@link com.projectmanager.clients.TaskLinkClient client} methods in the API.
     */
    public @NotNull TaskLinkClient getTaskLinkClient() { return this.taskLink; }
    /**
     * A collection of API methods relating to TaskMetadata
     *
     * @return A collection containing the {@link com.projectmanager.clients.TaskMetadataClient client} methods in the API.
     */
    public @NotNull TaskMetadataClient getTaskMetadataClient() { return this.taskMetadata; }
    /**
     * A collection of API methods relating to TaskRecurrency
     *
     * @return A collection containing the {@link com.projectmanager.clients.TaskRecurrencyClient client} methods in the API.
     */
    public @NotNull TaskRecurrencyClient getTaskRecurrencyClient() { return this.taskRecurrency; }
    /**
     * A collection of API methods relating to TaskStatus
     *
     * @return A collection containing the {@link com.projectmanager.clients.TaskStatusClient client} methods in the API.
     */
    public @NotNull TaskStatusClient getTaskStatusClient() { return this.taskStatus; }
    /**
     * A collection of API methods relating to TaskTag
     *
     * @return A collection containing the {@link com.projectmanager.clients.TaskTagClient client} methods in the API.
     */
    public @NotNull TaskTagClient getTaskTagClient() { return this.taskTag; }
    /**
     * A collection of API methods relating to TaskTodo
     *
     * @return A collection containing the {@link com.projectmanager.clients.TaskTodoClient client} methods in the API.
     */
    public @NotNull TaskTodoClient getTaskTodoClient() { return this.taskTodo; }
    /**
     * A collection of API methods relating to Teams
     *
     * @return A collection containing the {@link com.projectmanager.clients.TeamsClient client} methods in the API.
     */
    public @NotNull TeamsClient getTeamsClient() { return this.teams; }
    /**
     * A collection of API methods relating to Timesheet
     *
     * @return A collection containing the {@link com.projectmanager.clients.TimesheetClient client} methods in the API.
     */
    public @NotNull TimesheetClient getTimesheetClient() { return this.timesheet; }
    /**
     * A collection of API methods relating to UserRole
     *
     * @return A collection containing the {@link com.projectmanager.clients.UserRoleClient client} methods in the API.
     */
    public @NotNull UserRoleClient getUserRoleClient() { return this.userRole; }
    /**
     * A collection of API methods relating to Workload
     *
     * @return A collection containing the {@link com.projectmanager.clients.WorkloadClient client} methods in the API.
     */
    public @NotNull WorkloadClient getWorkloadClient() { return this.workload; }
    /**
     * A collection of API methods relating to WorkSpace
     *
     * @return A collection containing the {@link com.projectmanager.clients.WorkSpaceClient client} methods in the API.
     */
    public @NotNull WorkSpaceClient getWorkSpaceClient() { return this.workSpace; }
  
    /**
     * Construct a new API client to target the specific environment.
     *
     * @param env The environment to use, either "prd" for production or "sbx" for sandbox.
     * @return The API client to use
     */
    public static @NotNull ProjectManagerClient withEnvironment(@NotNull String env)
    {
        String url = env;
        switch (env)
        {
            case "production":
                url = "https://api.projectmanager.com";
                break;
        }
        return new ProjectManagerClient(url);
    }

    /**
     * Construct an unsafe client that uses a non-standard server; this can be necessary
     * when using proxy servers or an API gateway.  Please be careful when using this
     * mode.  You should prefer to use `withEnvironment()` instead wherever possible.
     *
     * @param unsafeUrl The custom environment URL to use for this client
     * @return The API client to use
     */
    public static @NotNull ProjectManagerClient withCustomEnvironment(@NotNull String unsafeUrl)
    {
        return new ProjectManagerClient(unsafeUrl);
    }

    /**
     * Configure this API client to use a JWT bearer token.
     *
     * 
     *
     * @param token The JWT bearer token to use for this API session
     * @return The API client to use
     */
    public @NotNull ProjectManagerClient withBearerToken(@NotNull String token)
    {
        this.bearerToken = token;
        return this;
    }

    /**
     * Configures this API client to use an application name.
     * 
     * @param appName The Application name to use for this API session
     * @return The API client to use
     */
    public @NotNull ProjectManagerClient withApplicationName(@NotNull String appName) {
        this.appName = appName;
        return this;
    }

    /**
     * The server URI to which this client connects
     *
     * @return The server URI
     */
    public @NotNull String getServerUri() {
        return this.serverUri;
    }

    /**
     * Returns the currently selected bearer token
     *
     * @return The bearer token
     */
    public @Nullable String getBearerToken() {
        return this.bearerToken;
    }

    /**
     * Returns the currently selected application name
     * 
     * @return The application name
     */
    public @Nullable String getAppName() {
        return this.appName;
    }
}
