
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
 * The user who made a change in a history.
 */
public class HistoryUserDto
{
    private @NotNull String id;
    private @Nullable String name;
    private @Nullable String firstName;
    private @Nullable String lastName;
    private @Nullable String shortName;
    private @Nullable String initials;
    private @Nullable String color;
    private @Nullable String avatarUrl;
    private @NotNull Boolean isActive;
    private @NotNull String resourceId;
    private @Nullable String userId;
    private @NotNull Double percentWork;

    /**
     * Primary constructor
     */
    public HistoryUserDto() {
    }

    /**
     * The user's resource id, or an empty id when the user can't be found.
     *
     * @return The field id
     */
    public @NotNull String getId() { return this.id; }
    /**
     * The user's resource id, or an empty id when the user can't be found.
     *
     * @param value The new value for id
     */
    public void setId(@NotNull String value) { this.id = value; }
    /**
     * Not set for a history; kept so the response keeps its existing fields.
     *
     * @return The field name
     */
    public @Nullable String getName() { return this.name; }
    /**
     * Not set for a history; kept so the response keeps its existing fields.
     *
     * @param value The new value for name
     */
    public void setName(@Nullable String value) { this.name = value; }
    /**
     * The user's first name.
     *
     * @return The field firstName
     */
    public @Nullable String getFirstName() { return this.firstName; }
    /**
     * The user's first name.
     *
     * @param value The new value for firstName
     */
    public void setFirstName(@Nullable String value) { this.firstName = value; }
    /**
     * The user's last name.
     *
     * @return The field lastName
     */
    public @Nullable String getLastName() { return this.lastName; }
    /**
     * The user's last name.
     *
     * @param value The new value for lastName
     */
    public void setLastName(@Nullable String value) { this.lastName = value; }
    /**
     * The user's short display name.
     *
     * @return The field shortName
     */
    public @Nullable String getShortName() { return this.shortName; }
    /**
     * The user's short display name.
     *
     * @param value The new value for shortName
     */
    public void setShortName(@Nullable String value) { this.shortName = value; }
    /**
     * The user's initials, shown when they have no avatar.
     *
     * @return The field initials
     */
    public @Nullable String getInitials() { return this.initials; }
    /**
     * The user's initials, shown when they have no avatar.
     *
     * @param value The new value for initials
     */
    public void setInitials(@Nullable String value) { this.initials = value; }
    /**
     * The colour shown behind the user's initials, as a hex code.
     *
     * @return The field color
     */
    public @Nullable String getColor() { return this.color; }
    /**
     * The colour shown behind the user's initials, as a hex code.
     *
     * @param value The new value for color
     */
    public void setColor(@Nullable String value) { this.color = value; }
    /**
     * The URL of the user's avatar image, if they have one.
     *
     * @return The field avatarUrl
     */
    public @Nullable String getAvatarUrl() { return this.avatarUrl; }
    /**
     * The URL of the user's avatar image, if they have one.
     *
     * @param value The new value for avatarUrl
     */
    public void setAvatarUrl(@Nullable String value) { this.avatarUrl = value; }
    /**
     * Whether the user is active in the workspace.
     *
     * @return The field isActive
     */
    public @NotNull Boolean getIsActive() { return this.isActive; }
    /**
     * Whether the user is active in the workspace.
     *
     * @param value The new value for isActive
     */
    public void setIsActive(@NotNull Boolean value) { this.isActive = value; }
    /**
     * Not set for a history; kept so the response keeps its existing fields.
     *
     * @return The field resourceId
     */
    public @NotNull String getResourceId() { return this.resourceId; }
    /**
     * Not set for a history; kept so the response keeps its existing fields.
     *
     * @param value The new value for resourceId
     */
    public void setResourceId(@NotNull String value) { this.resourceId = value; }
    /**
     * The id of the user who made the change, as recorded with it.
     *
     * @return The field userId
     */
    public @Nullable String getUserId() { return this.userId; }
    /**
     * The id of the user who made the change, as recorded with it.
     *
     * @param value The new value for userId
     */
    public void setUserId(@Nullable String value) { this.userId = value; }
    /**
     * Not set for a history; kept so the response keeps its existing fields.
     *
     * @return The field percentWork
     */
    public @NotNull Double getPercentWork() { return this.percentWork; }
    /**
     * Not set for a history; kept so the response keeps its existing fields.
     *
     * @param value The new value for percentWork
     */
    public void setPercentWork(@NotNull Double value) { this.percentWork = value; }
};
