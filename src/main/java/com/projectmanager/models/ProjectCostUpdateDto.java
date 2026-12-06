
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

import org.jetbrains.annotations.Nullable;

/**
 * The changes to make to an itemised cost.
 *
 * Only the values sent are changed; anything left out keeps its current value. The task and the
 * person can be cleared by sending them as null, and the description by sending it empty. A
 * cost's type can't be changed, and its tags, comments and files are managed separately.
 */
public class ProjectCostUpdateDto
{
    private @Nullable String name;
    private @Nullable String description;
    private @Nullable Double quantity;
    private @Nullable String unitId;
    private @Nullable Double unitCost;
    private @Nullable String categoryId;
    private @Nullable String taskId;
    private @Nullable String resourceId;
    private @Nullable String costDate;
    private @Nullable Boolean isBillable;
    private @Nullable Boolean isReimbursable;

    /**
     * Primary constructor
     */
    public ProjectCostUpdateDto() {
    }

    /**
     * The name of this cost, up to 250 characters. It can't be empty.
     *
     * @return The field name
     */
    public @Nullable String getName() { return this.name; }
    /**
     * The name of this cost, up to 250 characters. It can't be empty.
     *
     * @param value The new value for name
     */
    public void setName(@Nullable String value) { this.name = value; }
    /**
     * A description of this cost, in Markdown. It is stored exactly as sent; send an empty
     * description to remove it.
     *
     * @return The field description
     */
    public @Nullable String getDescription() { return this.description; }
    /**
     * A description of this cost, in Markdown. It is stored exactly as sent; send an empty
     * description to remove it.
     *
     * @param value The new value for description
     */
    public void setDescription(@Nullable String value) { this.description = value; }
    /**
     * How many units this cost is for, from 0 to 99,999 with up to two decimal places.
     *
     * @return The field quantity
     */
    public @Nullable Double getQuantity() { return this.quantity; }
    /**
     * How many units this cost is for, from 0 to 99,999 with up to two decimal places.
     *
     * @param value The new value for quantity
     */
    public void setQuantity(@Nullable Double value) { this.quantity = value; }
    /**
     * The unique identifier of the cost unit.
     *
     * @return The field unitId
     */
    public @Nullable String getUnitId() { return this.unitId; }
    /**
     * The unique identifier of the cost unit.
     *
     * @param value The new value for unitId
     */
    public void setUnitId(@Nullable String value) { this.unitId = value; }
    /**
     * The cost of one unit, from -90,000,000,000,000 to 90,000,000,000,000 with up to two decimal
     * places. Quantity × Unit Cost, rounded to two decimal places, must be within the same range,
     * with whichever of the two is not sent taken from the cost as it is.
     *
     * @return The field unitCost
     */
    public @Nullable Double getUnitCost() { return this.unitCost; }
    /**
     * The cost of one unit, from -90,000,000,000,000 to 90,000,000,000,000 with up to two decimal
     * places. Quantity × Unit Cost, rounded to two decimal places, must be within the same range,
     * with whichever of the two is not sent taken from the cost as it is.
     *
     * @param value The new value for unitCost
     */
    public void setUnitCost(@Nullable Double value) { this.unitCost = value; }
    /**
     * The unique identifier of the cost category.
     *
     * @return The field categoryId
     */
    public @Nullable String getCategoryId() { return this.categoryId; }
    /**
     * The unique identifier of the cost category.
     *
     * @param value The new value for categoryId
     */
    public void setCategoryId(@Nullable String value) { this.categoryId = value; }
    /**
     * The unique identifier of the task this cost belongs to. It must be a task in the cost's
     * project, which can be a summary task. Send null to move the cost to the project itself.
     *
     * @return The field taskId
     */
    public @Nullable String getTaskId() { return this.taskId; }
    /**
     * The unique identifier of the task this cost belongs to. It must be a task in the cost's
     * project, which can be a summary task. Send null to move the cost to the project itself.
     *
     * @param value The new value for taskId
     */
    public void setTaskId(@Nullable String value) { this.taskId = value; }
    /**
     * The unique identifier of the person this cost is for: any Resource in the workspace. It is
     * a label only and doesn't change the unit cost. Send null to remove the person.
     *
     * @return The field resourceId
     */
    public @Nullable String getResourceId() { return this.resourceId; }
    /**
     * The unique identifier of the person this cost is for: any Resource in the workspace. It is
     * a label only and doesn't change the unit cost. Send null to remove the person.
     *
     * @param value The new value for resourceId
     */
    public void setResourceId(@Nullable String value) { this.resourceId = value; }
    /**
     * The date of this cost.
     *
     * @return The field costDate
     */
    public @Nullable String getCostDate() { return this.costDate; }
    /**
     * The date of this cost.
     *
     * @param value The new value for costDate
     */
    public void setCostDate(@Nullable String value) { this.costDate = value; }
    /**
     * True if this cost can be billed to the customer.
     *
     * @return The field isBillable
     */
    public @Nullable Boolean getIsBillable() { return this.isBillable; }
    /**
     * True if this cost can be billed to the customer.
     *
     * @param value The new value for isBillable
     */
    public void setIsBillable(@Nullable Boolean value) { this.isBillable = value; }
    /**
     * True if this cost should be reimbursed to whoever paid it.
     *
     * @return The field isReimbursable
     */
    public @Nullable Boolean getIsReimbursable() { return this.isReimbursable; }
    /**
     * True if this cost should be reimbursed to whoever paid it.
     *
     * @param value The new value for isReimbursable
     */
    public void setIsReimbursable(@Nullable Boolean value) { this.isReimbursable = value; }
};
