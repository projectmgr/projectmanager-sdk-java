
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
 * The changes to make to a workspace unit of measure for project costs. Only the values sent
 * change; anything left out keeps its current value.
 */
public class ProjectCostUnitUpdateDto
{
    private @Nullable String name;
    private @Nullable Boolean isDefault;

    /**
     * Primary constructor
     */
    public ProjectCostUnitUpdateDto() {
    }

    /**
     * The new name of the unit, up to 50 characters. It must not match the name of another unit
     * in the workspace, ignoring case and surrounding spaces. Each and Hour can't be renamed.
     *
     * @return The field name
     */
    public @Nullable String getName() { return this.name; }
    /**
     * The new name of the unit, up to 50 characters. It must not match the name of another unit
     * in the workspace, ignoring case and surrounding spaces. Each and Hour can't be renamed.
     *
     * @param value The new value for name
     */
    public void setName(@Nullable String value) { this.name = value; }
    /**
     * True to make this unit the default, the unit a cost gets when it's created without one.
     * The unit that held the role loses it. False isn't accepted: the workspace always has a
     * default, so the role is moved by making another unit the default.
     *
     * @return The field isDefault
     */
    public @Nullable Boolean getIsDefault() { return this.isDefault; }
    /**
     * True to make this unit the default, the unit a cost gets when it's created without one.
     * The unit that held the role loses it. False isn't accepted: the workspace always has a
     * default, so the role is moved by making another unit the default.
     *
     * @param value The new value for isDefault
     */
    public void setIsDefault(@Nullable Boolean value) { this.isDefault = value; }
};
