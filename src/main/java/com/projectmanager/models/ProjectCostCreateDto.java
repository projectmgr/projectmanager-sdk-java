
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
 * The data used to create an itemised cost on a Project.
 *
 * Only Name is required. Every other value has a default: Type is Planned, Quantity is 1,
 * Unit Cost is 0, Date is today, and Unit and Category are the workspace's defaults. Tags,
 * comments and files are added after the cost is created.
 */
public class ProjectCostCreateDto
{
    private @Nullable String costType;
    private @NotNull String name;
    private @Nullable String description;
    private @Nullable Double quantity;
    private @Nullable String unitId;
    private @Nullable Double unitCost;
    private @Nullable String categoryId;
    private @Nullable String taskId;
    private @Nullable String resourceId;
    private @Nullable String costDate;
    private @NotNull Boolean isBillable;
    private @NotNull Boolean isReimbursable;

    /**
     * Primary constructor
     */
    public ProjectCostCreateDto() {
    }

    /**
     * Planned or Actual. Defaults to Planned.
     *
     * @return The field costType
     */
    public @Nullable String getCostType() { return this.costType; }
    /**
     * Planned or Actual. Defaults to Planned.
     *
     * @param value The new value for costType
     */
    public void setCostType(@Nullable String value) { this.costType = value; }
    /**
     * The name of this cost, up to 250 characters. Required.
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The name of this cost, up to 250 characters. Required.
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
    /**
     * A description of this cost, in Markdown. It is stored exactly as sent.
     *
     * @return The field description
     */
    public @Nullable String getDescription() { return this.description; }
    /**
     * A description of this cost, in Markdown. It is stored exactly as sent.
     *
     * @param value The new value for description
     */
    public void setDescription(@Nullable String value) { this.description = value; }
    /**
     * How many units this cost is for, from 0 to 99,999 with up to two decimal places.
     * Defaults to 1.
     *
     * @return The field quantity
     */
    public @Nullable Double getQuantity() { return this.quantity; }
    /**
     * How many units this cost is for, from 0 to 99,999 with up to two decimal places.
     * Defaults to 1.
     *
     * @param value The new value for quantity
     */
    public void setQuantity(@Nullable Double value) { this.quantity = value; }
    /**
     * The unique identifier of the cost unit. Defaults to the workspace's default unit.
     *
     * @return The field unitId
     */
    public @Nullable String getUnitId() { return this.unitId; }
    /**
     * The unique identifier of the cost unit. Defaults to the workspace's default unit.
     *
     * @param value The new value for unitId
     */
    public void setUnitId(@Nullable String value) { this.unitId = value; }
    /**
     * The cost of one unit, from -90,000,000,000,000 to 90,000,000,000,000 with up to two decimal
     * places. Defaults to 0. Quantity × Unit Cost, rounded to two decimal places, must be within
     * the same range.
     *
     * @return The field unitCost
     */
    public @Nullable Double getUnitCost() { return this.unitCost; }
    /**
     * The cost of one unit, from -90,000,000,000,000 to 90,000,000,000,000 with up to two decimal
     * places. Defaults to 0. Quantity × Unit Cost, rounded to two decimal places, must be within
     * the same range.
     *
     * @param value The new value for unitCost
     */
    public void setUnitCost(@Nullable Double value) { this.unitCost = value; }
    /**
     * The unique identifier of the cost category. Defaults to the workspace's default category.
     *
     * @return The field categoryId
     */
    public @Nullable String getCategoryId() { return this.categoryId; }
    /**
     * The unique identifier of the cost category. Defaults to the workspace's default category.
     *
     * @param value The new value for categoryId
     */
    public void setCategoryId(@Nullable String value) { this.categoryId = value; }
    /**
     * The unique identifier of the task this cost belongs to. It must be a task in this project,
     * which can be a summary task. Leave it empty for a cost on the project itself.
     *
     * @return The field taskId
     */
    public @Nullable String getTaskId() { return this.taskId; }
    /**
     * The unique identifier of the task this cost belongs to. It must be a task in this project,
     * which can be a summary task. Leave it empty for a cost on the project itself.
     *
     * @param value The new value for taskId
     */
    public void setTaskId(@Nullable String value) { this.taskId = value; }
    /**
     * The unique identifier of the person this cost is for: any Resource in the workspace. It is
     * a label only and doesn't change the unit cost.
     *
     * @return The field resourceId
     */
    public @Nullable String getResourceId() { return this.resourceId; }
    /**
     * The unique identifier of the person this cost is for: any Resource in the workspace. It is
     * a label only and doesn't change the unit cost.
     *
     * @param value The new value for resourceId
     */
    public void setResourceId(@Nullable String value) { this.resourceId = value; }
    /**
     * The date of this cost. Defaults to today.
     *
     * @return The field costDate
     */
    public @Nullable String getCostDate() { return this.costDate; }
    /**
     * The date of this cost. Defaults to today.
     *
     * @param value The new value for costDate
     */
    public void setCostDate(@Nullable String value) { this.costDate = value; }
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
};
