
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
 * The changes to make to a workspace category for project costs. Only the values sent change;
 * anything left out keeps its current value.
 */
public class ProjectCostCategoryUpdateDto
{
    private @Nullable String name;
    private @Nullable String colour;
    private @Nullable Boolean isDefault;
    private @Nullable Boolean isResourceDefault;

    /**
     * Primary constructor
     */
    public ProjectCostCategoryUpdateDto() {
    }

    /**
     * The new name of the category, up to 250 characters. It must not match the name of another
     * category in the workspace, ignoring case and surrounding spaces. "No Category" can't be
     * renamed.
     *
     * @return The field name
     */
    public @Nullable String getName() { return this.name; }
    /**
     * The new name of the category, up to 250 characters. It must not match the name of another
     * category in the workspace, ignoring case and surrounding spaces. "No Category" can't be
     * renamed.
     *
     * @param value The new value for name
     */
    public void setName(@Nullable String value) { this.name = value; }
    /**
     * The colour the category is shown in.
     *
     * @return The field colour
     */
    public @Nullable String getColour() { return this.colour; }
    /**
     * The colour the category is shown in.
     *
     * @param value The new value for colour
     */
    public void setColour(@Nullable String value) { this.colour = value; }
    /**
     * True to make this category the default, the category a cost gets when it's created without
     * one. The category that held the role loses it. False isn't accepted: the workspace always
     * has a default, so the role is moved by making another category the default.
     *
     * @return The field isDefault
     */
    public @Nullable Boolean getIsDefault() { return this.isDefault; }
    /**
     * True to make this category the default, the category a cost gets when it's created without
     * one. The category that held the role loses it. False isn't accepted: the workspace always
     * has a default, so the role is moved by making another category the default.
     *
     * @param value The new value for isDefault
     */
    public void setIsDefault(@Nullable Boolean value) { this.isDefault = value; }
    /**
     * True to make this category the resource default, the category new resource costs get.
     * Existing resource costs keep their category. The category that held the role loses it.
     * False isn't accepted: the workspace always has a resource default, so the role is moved by
     * making another category the resource default.
     *
     * @return The field isResourceDefault
     */
    public @Nullable Boolean getIsResourceDefault() { return this.isResourceDefault; }
    /**
     * True to make this category the resource default, the category new resource costs get.
     * Existing resource costs keep their category. The category that held the role loses it.
     * False isn't accepted: the workspace always has a resource default, so the role is moved by
     * making another category the resource default.
     *
     * @param value The new value for isResourceDefault
     */
    public void setIsResourceDefault(@Nullable Boolean value) { this.isResourceDefault = value; }
};
