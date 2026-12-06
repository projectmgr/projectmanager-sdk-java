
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
 * One line of an item's change history: what changed, how, who changed it and when.
 */
public class EntityHistoryDto
{
    private @NotNull Long id;
    private @NotNull String type;
    private @NotNull String action;
    private @NotNull HistoryDataDto data;
    private @NotNull HistoryUserDto modifier;
    private @NotNull String date;
    private @Nullable String applicationName;
    private @Nullable String tokenId;
    private @Nullable String tokenName;

    /**
     * Primary constructor
     */
    public EntityHistoryDto() {
    }

    /**
     * The line's id, unique within one history. Lines worked out from events rather than stored,
     * such as a project cost's, have negative ids.
     *
     * @return The field id
     */
    public @NotNull Long getId() { return this.id; }
    /**
     * The line's id, unique within one history. Lines worked out from events rather than stored,
     * such as a project cost's, have negative ids.
     *
     * @param value The new value for id
     */
    public void setId(@NotNull Long value) { this.id = value; }
    /**
     * What changed: the field or part of the item, such as name, quantity or tag.
     *
     * @return The field type
     */
    public @NotNull String getType() { return this.type; }
    /**
     * What changed: the field or part of the item, such as name, quantity or tag.
     *
     * @param value The new value for type
     */
    public void setType(@NotNull String value) { this.type = value; }
    /**
     * How it changed, such as created, changed, added, removed, deleted or restored.
     *
     * @return The field action
     */
    public @NotNull String getAction() { return this.action; }
    /**
     * How it changed, such as created, changed, added, removed, deleted or restored.
     *
     * @param value The new value for action
     */
    public void setAction(@NotNull String value) { this.action = value; }
    /**
     * The values before and after the change.
     *
     * @return The field data
     */
    public @NotNull HistoryDataDto getData() { return this.data; }
    /**
     * The values before and after the change.
     *
     * @param value The new value for data
     */
    public void setData(@NotNull HistoryDataDto value) { this.data = value; }
    /**
     * The user who made the change.
     *
     * @return The field modifier
     */
    public @NotNull HistoryUserDto getModifier() { return this.modifier; }
    /**
     * The user who made the change.
     *
     * @param value The new value for modifier
     */
    public void setModifier(@NotNull HistoryUserDto value) { this.modifier = value; }
    /**
     * When the change was made, in UTC.
     *
     * @return The field date
     */
    public @NotNull String getDate() { return this.date; }
    /**
     * When the change was made, in UTC.
     *
     * @param value The new value for date
     */
    public void setDate(@NotNull String value) { this.date = value; }
    /**
     * The application that made the change, when it was made through the API.
     *
     * @return The field applicationName
     */
    public @Nullable String getApplicationName() { return this.applicationName; }
    /**
     * The application that made the change, when it was made through the API.
     *
     * @param value The new value for applicationName
     */
    public void setApplicationName(@Nullable String value) { this.applicationName = value; }
    /**
     * The id of the API key that made the change, when it was made through the API.
     *
     * @return The field tokenId
     */
    public @Nullable String getTokenId() { return this.tokenId; }
    /**
     * The id of the API key that made the change, when it was made through the API.
     *
     * @param value The new value for tokenId
     */
    public void setTokenId(@Nullable String value) { this.tokenId = value; }
    /**
     * The name of the API key that made the change, when it was made through the API.
     *
     * @return The field tokenName
     */
    public @Nullable String getTokenName() { return this.tokenName; }
    /**
     * The name of the API key that made the change, when it was made through the API.
     *
     * @param value The new value for tokenName
     */
    public void setTokenName(@Nullable String value) { this.tokenName = value; }
};
