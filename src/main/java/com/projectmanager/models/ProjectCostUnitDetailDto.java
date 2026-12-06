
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

/**
 * A workspace unit of measure for project costs, with the roles it holds in the workspace.
 * Returned by the unit endpoints for the unit picker and editor; a cost's own unit carries only
 * its id and name.
 */
public class ProjectCostUnitDetailDto
{
    private @NotNull String id;
    private @NotNull String name;
    private @NotNull Boolean isDefault;
    private @NotNull Boolean isResourceDefault;
    private @NotNull Boolean isSystem;

    /**
     * Primary constructor
     */
    public ProjectCostUnitDetailDto() {
    }

    /**
     * The unique identifier of the unit.
     *
     * @return The field id
     */
    public @NotNull String getId() { return this.id; }
    /**
     * The unique identifier of the unit.
     *
     * @param value The new value for id
     */
    public void setId(@NotNull String value) { this.id = value; }
    /**
     * The name of the unit.
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The name of the unit.
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
    /**
     * True if this is the unit a cost gets when it's created without one. Exactly one unit in the
     * workspace is the default.
     *
     * @return The field isDefault
     */
    public @NotNull Boolean getIsDefault() { return this.isDefault; }
    /**
     * True if this is the unit a cost gets when it's created without one. Exactly one unit in the
     * workspace is the default.
     *
     * @param value The new value for isDefault
     */
    public void setIsDefault(@NotNull Boolean value) { this.isDefault = value; }
    /**
     * True if this is the unit resource costs are measured in. Always Hour: the role can't be
     * moved.
     *
     * @return The field isResourceDefault
     */
    public @NotNull Boolean getIsResourceDefault() { return this.isResourceDefault; }
    /**
     * True if this is the unit resource costs are measured in. Always Hour: the role can't be
     * moved.
     *
     * @param value The new value for isResourceDefault
     */
    public void setIsResourceDefault(@NotNull Boolean value) { this.isResourceDefault = value; }
    /**
     * True for Each and Hour, which every workspace has. They can't be renamed or deleted, but
     * either can be made the default. When the unit holding the default is deleted, the role
     * returns to Each.
     *
     * @return The field isSystem
     */
    public @NotNull Boolean getIsSystem() { return this.isSystem; }
    /**
     * True for Each and Hour, which every workspace has. They can't be renamed or deleted, but
     * either can be made the default. When the unit holding the default is deleted, the role
     * returns to Each.
     *
     * @param value The new value for isSystem
     */
    public void setIsSystem(@NotNull Boolean value) { this.isSystem = value; }
};
