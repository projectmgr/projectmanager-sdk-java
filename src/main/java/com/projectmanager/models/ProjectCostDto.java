
/**
 * ProjectManager API for Java
 *
 * (c) ProjectManager.com, Inc.
 *
 * For the full copyright and license information, please view the LICENSE
 * file that was distributed with this source code.
 *
 * @author     ProjectManager.com <support@projectmanager.com>
 * @copyright  ProjectManager.com, Inc.
 * @link       https://github.com/projectmgr/projectmanager-sdk-java
 */


package com.projectmanager.models;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * A cost on a Project: a planned or actual amount, optionally on one of the project's tasks.
 *
 * The related unit, category, task, person, tags, comments and files are given by id, or are
 * left out. Each can be included in full as an expansion; an expansion that wasn't requested is
 * left out of the response. The numbers of comments and files are always included.
 */
public class ProjectCostDto
{
    private @NotNull String id;
    private @NotNull String projectId;
    private @NotNull String costType;
    private @NotNull String costSource;
    private @NotNull String name;
    private @NotNull String description;
    private @NotNull Double quantity;
    private @NotNull String unitId;
    private @NotNull Double unitCost;
    private @NotNull Double totalCost;
    private @NotNull String categoryId;
    private @Nullable String taskId;
    private @Nullable String resourceId;
    private @NotNull String costDate;
    private @NotNull Boolean isBillable;
    private @NotNull Boolean isReimbursable;
    private @NotNull String createBy;
    private @NotNull String createDate;
    private @NotNull String modifyBy;
    private @NotNull String modifyDate;
    private @NotNull Integer commentCount;
    private @NotNull Integer fileCount;
    private @Nullable ProjectCostUnitDto unit;
    private @Nullable ProjectCostCategoryDto category;
    private @Nullable ProjectCostTagDto[] tags;
    private @Nullable ProjectCostFileDto[] files;
    private @Nullable ProjectCostCommentDto[] comments;
    private @Nullable ProjectCostTaskDto task;
    private @Nullable ProjectCostResourceDto resource;

    /**
     * Primary constructor
     */
    public ProjectCostDto() {
    }

    /**
     * The unique identifier of this cost.
     *
     * @return The field id
     */
    public @NotNull String getId() { return this.id; }
    /**
     * The unique identifier of this cost.
     *
     * @param value The new value for id
     */
    public void setId(@NotNull String value) { this.id = value; }
    /**
     * The unique identifier of the project this cost belongs to.
     *
     * @return The field projectId
     */
    public @NotNull String getProjectId() { return this.projectId; }
    /**
     * The unique identifier of the project this cost belongs to.
     *
     * @param value The new value for projectId
     */
    public void setProjectId(@NotNull String value) { this.projectId = value; }
    /**
     * Planned or Actual.
     *
     * @return The field costType
     */
    public @NotNull String getCostType() { return this.costType; }
    /**
     * Planned or Actual.
     *
     * @param value The new value for costType
     */
    public void setCostType(@NotNull String value) { this.costType = value; }
    /**
     * ItemisedCost for a cost entered by a user, or ResourceCost for one that comes from a person's
     * allocations or timesheets.
     *
     * @return The field costSource
     */
    public @NotNull String getCostSource() { return this.costSource; }
    /**
     * ItemisedCost for a cost entered by a user, or ResourceCost for one that comes from a person's
     * allocations or timesheets.
     *
     * @param value The new value for costSource
     */
    public void setCostSource(@NotNull String value) { this.costSource = value; }
    /**
     * The name of this cost.
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The name of this cost.
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
    /**
     * A description of this cost, in Markdown. Empty when the cost has none.
     *
     * @return The field description
     */
    public @NotNull String getDescription() { return this.description; }
    /**
     * A description of this cost, in Markdown. Empty when the cost has none.
     *
     * @param value The new value for description
     */
    public void setDescription(@NotNull String value) { this.description = value; }
    /**
     * How many units this cost is for.
     *
     * @return The field quantity
     */
    public @NotNull Double getQuantity() { return this.quantity; }
    /**
     * How many units this cost is for.
     *
     * @param value The new value for quantity
     */
    public void setQuantity(@NotNull Double value) { this.quantity = value; }
    /**
     * The unique identifier of the cost unit.
     *
     * @return The field unitId
     */
    public @NotNull String getUnitId() { return this.unitId; }
    /**
     * The unique identifier of the cost unit.
     *
     * @param value The new value for unitId
     */
    public void setUnitId(@NotNull String value) { this.unitId = value; }
    /**
     * The cost of one unit.
     *
     * @return The field unitCost
     */
    public @NotNull Double getUnitCost() { return this.unitCost; }
    /**
     * The cost of one unit.
     *
     * @param value The new value for unitCost
     */
    public void setUnitCost(@NotNull Double value) { this.unitCost = value; }
    /**
     * Quantity multiplied by Unit Cost, rounded to two decimal places.
     *
     * @return The field totalCost
     */
    public @NotNull Double getTotalCost() { return this.totalCost; }
    /**
     * Quantity multiplied by Unit Cost, rounded to two decimal places.
     *
     * @param value The new value for totalCost
     */
    public void setTotalCost(@NotNull Double value) { this.totalCost = value; }
    /**
     * The unique identifier of the cost category.
     *
     * @return The field categoryId
     */
    public @NotNull String getCategoryId() { return this.categoryId; }
    /**
     * The unique identifier of the cost category.
     *
     * @param value The new value for categoryId
     */
    public void setCategoryId(@NotNull String value) { this.categoryId = value; }
    /**
     * The unique identifier of the task this cost belongs to, or null for a cost on the project
     * itself.
     *
     * @return The field taskId
     */
    public @Nullable String getTaskId() { return this.taskId; }
    /**
     * The unique identifier of the task this cost belongs to, or null for a cost on the project
     * itself.
     *
     * @param value The new value for taskId
     */
    public void setTaskId(@Nullable String value) { this.taskId = value; }
    /**
     * The unique identifier of the person this cost is for, if any.
     *
     * @return The field resourceId
     */
    public @Nullable String getResourceId() { return this.resourceId; }
    /**
     * The unique identifier of the person this cost is for, if any.
     *
     * @param value The new value for resourceId
     */
    public void setResourceId(@Nullable String value) { this.resourceId = value; }
    /**
     * The date of this cost.
     *
     * @return The field costDate
     */
    public @NotNull String getCostDate() { return this.costDate; }
    /**
     * The date of this cost.
     *
     * @param value The new value for costDate
     */
    public void setCostDate(@NotNull String value) { this.costDate = value; }
    /**
     * True if this cost can be billed to the customer.
     *
     * @return The field isBillable
     */
    public @NotNull Boolean getIsBillable() { return this.isBillable; }
    /**
     * True if this cost can be billed to the customer.
     *
     * @param value The new value for isBillable
     */
    public void setIsBillable(@NotNull Boolean value) { this.isBillable = value; }
    /**
     * True if this cost should be reimbursed to whoever paid it.
     *
     * @return The field isReimbursable
     */
    public @NotNull Boolean getIsReimbursable() { return this.isReimbursable; }
    /**
     * True if this cost should be reimbursed to whoever paid it.
     *
     * @param value The new value for isReimbursable
     */
    public void setIsReimbursable(@NotNull Boolean value) { this.isReimbursable = value; }
    /**
     * The unique identifier of the user who created this cost.
     *
     * @return The field createBy
     */
    public @NotNull String getCreateBy() { return this.createBy; }
    /**
     * The unique identifier of the user who created this cost.
     *
     * @param value The new value for createBy
     */
    public void setCreateBy(@NotNull String value) { this.createBy = value; }
    /**
     * When this cost was created.
     *
     * @return The field createDate
     */
    public @NotNull String getCreateDate() { return this.createDate; }
    /**
     * When this cost was created.
     *
     * @param value The new value for createDate
     */
    public void setCreateDate(@NotNull String value) { this.createDate = value; }
    /**
     * The unique identifier of the user who last changed this cost.
     *
     * @return The field modifyBy
     */
    public @NotNull String getModifyBy() { return this.modifyBy; }
    /**
     * The unique identifier of the user who last changed this cost.
     *
     * @param value The new value for modifyBy
     */
    public void setModifyBy(@NotNull String value) { this.modifyBy = value; }
    /**
     * When this cost was last changed.
     *
     * @return The field modifyDate
     */
    public @NotNull String getModifyDate() { return this.modifyDate; }
    /**
     * When this cost was last changed.
     *
     * @param value The new value for modifyDate
     */
    public void setModifyDate(@NotNull String value) { this.modifyDate = value; }
    /**
     * The number of comments on this cost. Always included, whether or not the comments are.
     *
     * @return The field commentCount
     */
    public @NotNull Integer getCommentCount() { return this.commentCount; }
    /**
     * The number of comments on this cost. Always included, whether or not the comments are.
     *
     * @param value The new value for commentCount
     */
    public void setCommentCount(@NotNull Integer value) { this.commentCount = value; }
    /**
     * The number of files attached to this cost. Always included, whether or not the files are.
     *
     * @return The field fileCount
     */
    public @NotNull Integer getFileCount() { return this.fileCount; }
    /**
     * The number of files attached to this cost. Always included, whether or not the files are.
     *
     * @param value The new value for fileCount
     */
    public void setFileCount(@NotNull Integer value) { this.fileCount = value; }
    /**
     * The cost unit. Only included with the `unit` expansion.
     *
     * @return The field unit
     */
    public @Nullable ProjectCostUnitDto getUnit() { return this.unit; }
    /**
     * The cost unit. Only included with the `unit` expansion.
     *
     * @param value The new value for unit
     */
    public void setUnit(@Nullable ProjectCostUnitDto value) { this.unit = value; }
    /**
     * The cost category. Only included with the `category` expansion.
     *
     * @return The field category
     */
    public @Nullable ProjectCostCategoryDto getCategory() { return this.category; }
    /**
     * The cost category. Only included with the `category` expansion.
     *
     * @param value The new value for category
     */
    public void setCategory(@Nullable ProjectCostCategoryDto value) { this.category = value; }
    /**
     * The workspace tags on this cost, with their names and colors. Only included with the
     * `tags` expansion.
     *
     * @return The field tags
     */
    public @Nullable ProjectCostTagDto[] getTags() { return this.tags; }
    /**
     * The workspace tags on this cost, with their names and colors. Only included with the
     * `tags` expansion.
     *
     * @param value The new value for tags
     */
    public void setTags(@Nullable ProjectCostTagDto[] value) { this.tags = value; }
    /**
     * The files attached to this cost. Only included with the `files` expansion.
     *
     * @return The field files
     */
    public @Nullable ProjectCostFileDto[] getFiles() { return this.files; }
    /**
     * The files attached to this cost. Only included with the `files` expansion.
     *
     * @param value The new value for files
     */
    public void setFiles(@Nullable ProjectCostFileDto[] value) { this.files = value; }
    /**
     * The comments on this cost, oldest first. Only included with the `comments` expansion.
     *
     * @return The field comments
     */
    public @Nullable ProjectCostCommentDto[] getComments() { return this.comments; }
    /**
     * The comments on this cost, oldest first. Only included with the `comments` expansion.
     *
     * @param value The new value for comments
     */
    public void setComments(@Nullable ProjectCostCommentDto[] value) { this.comments = value; }
    /**
     * The task this cost belongs to, if any. Only included with the `task` expansion.
     *
     * @return The field task
     */
    public @Nullable ProjectCostTaskDto getTask() { return this.task; }
    /**
     * The task this cost belongs to, if any. Only included with the `task` expansion.
     *
     * @param value The new value for task
     */
    public void setTask(@Nullable ProjectCostTaskDto value) { this.task = value; }
    /**
     * The person this cost is for, if any. Only included with the `resource` expansion.
     *
     * @return The field resource
     */
    public @Nullable ProjectCostResourceDto getResource() { return this.resource; }
    /**
     * The person this cost is for, if any. Only included with the `resource` expansion.
     *
     * @param value The new value for resource
     */
    public void setResource(@Nullable ProjectCostResourceDto value) { this.resource = value; }
};
