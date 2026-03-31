package net.metaquotes.channels;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatDialog {
    private static final short CHAT_PERMISSION_FLAG_ADMIN = 4;
    private static final short CHAT_PERMISSION_FLAG_MODERATE = 2;
    private static final short CHAT_PERMISSION_FLAG_WRITE = 1;
    private static final long F_CLOSED = 16;
    private static final long F_HIDDEN = 8;
    private static final long F_LIMITED = 4;
    private static final long F_MUTE = 32;
    private static final long F_PRE_SUBSCRIBE = 64;
    private static final long F_PUBLIC = 2;
    private static final long F_SUBSCRIBED = 128;
    private static final long F_VERIFIED = 256;
    public static final short T_CHANNEL = 3;
    public static final short T_GROUP = 2;
    public static final short T_NONE = 0;
    public static final short T_PRIVATE = 1;
    public final long author;
    public final String avatar;
    public final byte[] avatarHash;
    public final String description;
    public final long flags;
    public final long id;
    public final String inviteLink;
    public final int language;
    public final long lastAccess;
    public final long lastSeen;
    public final String links;
    public final String name;
    public final int permissions;
    public final long time;
    public final String titleMessage;
    public final int titleMessageFlags;
    public final long titleMessageId;
    public final short titleMime;
    public final short titleType;
    public final long titleUser;
    public final int totalUsers;
    public final short type;
    public final int unreadCount;

    public ChatDialog(String str, String str2, long j, long j2, int i, short s, short s2, byte[] bArr, String str3, String str4, String str5, String str6, long j3, long j4, long j5, long j6, short s3, long j7, int i2, int i3, int i4, long j8, int i5) {
        this.name = str;
        this.titleMessage = str2;
        this.titleMessageId = j;
        this.titleUser = j2;
        this.titleMessageFlags = i;
        this.titleType = s;
        this.titleMime = s2;
        this.avatarHash = bArr;
        this.avatar = str3;
        this.description = str4;
        this.links = str5;
        this.inviteLink = str6;
        this.id = j3;
        this.author = j4;
        this.lastAccess = j5;
        this.time = j6;
        this.type = s3;
        this.flags = j7;
        this.unreadCount = i2;
        this.permissions = i3;
        this.totalUsers = i4;
        this.lastSeen = j8;
        this.language = i5;
    }

    public boolean canInviteUser() {
        if (isClosed()) {
            return false;
        }
        if (hasPermissionAdmin() || hasPermissionModerator()) {
            return true;
        }
        return !isLimited() && this.permissions > 0;
    }

    public long getId() {
        return this.id;
    }

    public String getInviteLink() {
        return this.inviteLink;
    }

    public boolean hasPermissionAdmin() {
        return (this.permissions & 4) != 0;
    }

    public boolean hasPermissionModerator() {
        return (this.permissions & 2) != 0;
    }

    public boolean hasPermissionWriter() {
        return (this.permissions & 1) != 0;
    }

    public boolean isChannel() {
        return this.type == 3;
    }

    public boolean isClosed() {
        return (this.flags & F_CLOSED) != 0;
    }

    public boolean isDescriptionEnable() {
        short s = this.type;
        return s == 3 || s == 2;
    }

    public boolean isGroup() {
        return this.type == 2;
    }

    public boolean isHidden() {
        return (this.flags & F_HIDDEN) != 0;
    }

    public boolean isLimited() {
        return (this.flags & F_LIMITED) != 0 || this.type == 3;
    }

    public boolean isLinksEnable() {
        short s = this.type;
        return s == 3 || s == 2;
    }

    public boolean isMql5SystemUser() {
        return this.author == 18799;
    }

    public boolean isMuted() {
        return (this.flags & F_MUTE) != 0;
    }

    public boolean isPreSubscribe() {
        return (this.flags & F_PRE_SUBSCRIBE) != 0;
    }

    public boolean isPrivate() {
        return this.type == 1;
    }

    public boolean isPublic() {
        return (this.flags & F_PUBLIC) != 0;
    }

    public boolean isSubscribed() {
        return (this.flags & F_SUBSCRIBED) != 0;
    }

    public boolean isUnseen() {
        return this.lastSeen < this.titleMessageId;
    }

    public boolean isVerified() {
        return (this.flags & F_VERIFIED) != 0;
    }
}
