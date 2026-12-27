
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
 * The data used to create a workspace category for project costs.
 *
 * Only Name is required. A new category is grey and holds neither default unless asked to.
 */
public class ProjectCostCategoryCreateDto
{
    private @NotNull String name;
    private @Nullable String colour;
    private @Nullable Boolean isDefault;
    private @Nullable Boolean isResourceDefault;

    /**
     * Primary constructor
     */
    public ProjectCostCategoryCreateDto() {
    }

    /**
     * The name of the category, up to 250 characters. Required, and must not match the name of
     * another category in the workspace, ignoring case and surrounding spaces.
     *
     * @return The field name
     */
    public @NotNull String getName() { return this.name; }
    /**
     * The name of the category, up to 250 characters. Required, and must not match the name of
     * another category in the workspace, ignoring case and surrounding spaces.
     *
     * @param value The new value for name
     */
    public void setName(@NotNull String value) { this.name = value; }
    /**
     * The colour the category is shown in. Defaults to Grey.
     *
     * @return The field colour
     */
    public @Nullable String getColour() { return this.colour; }
    /**
     * The colour the category is shown in. Defaults to Grey.
     *
     * @param value The new value for colour
     */
    public void setColour(@Nullable String value) { this.colour = value; }
    /**
     * True to make the new category the default, the category a cost gets when it's created
     * without one. The category that held the role loses it. Defaults to false.
     *
     * @return The field isDefault
     */
    public @Nullable Boolean getIsDefault() { return this.isDefault; }
    /**
     * True to make the new category the default, the category a cost gets when it's created
     * without one. The category that held the role loses it. Defaults to false.
     *
     * @param value The new value for isDefault
     */
    public void setIsDefault(@Nullable Boolean value) { this.isDefault = value; }
    /**
     * True to make the new category the resource default, the category new resource costs get.
     * The category that held the role loses it. Defaults to false.
     *
     * @return The field isResourceDefault
     */
    public @Nullable Boolean getIsResourceDefault() { return this.isResourceDefault; }
    /**
     * True to make the new category the resource default, the category new resource costs get.
     * The category that held the role loses it. Defaults to false.
     *
     * @param value The new value for isResourceDefault
     */
    public void setIsResourceDefault(@Nullable Boolean value) { this.isResourceDefault = value; }
};
