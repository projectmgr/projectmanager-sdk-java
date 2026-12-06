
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
 * The data used to create a workspace unit of measure for project costs.
 *
 * Only Name is required. A new unit isn't the default unless asked to be.
 */
public class ProjectCostUnitCreateDto
{
    private @NotNull String name;
    private @Nullable Boolean isDefault;

    /**
     * Primary constructor
     */
    public ProjectCostUnitCreateDto() {
    }

    /**
     * The name of the unit, up to 50 characters. Required, and must not match the name of another
     * unit in the workspace, ignoring case and surrounding spaces.
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The name of the unit, up to 50 characters. Required, and must not match the name of another
     * unit in the workspace, ignoring case and surrounding spaces.
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
    /**
     * True to make the new unit the default, the unit a cost gets when it's created without one.
     * The unit that held the role loses it. Defaults to false.
     *
     * @return The field isDefault
     */
    public @Nullable Boolean getIsDefault() { return this.isDefault; }
    /**
     * True to make the new unit the default, the unit a cost gets when it's created without one.
     * The unit that held the role loses it. Defaults to false.
     *
     * @param value The new value for isDefault
     */
    public void setIsDefault(@Nullable Boolean value) { this.isDefault = value; }
};
