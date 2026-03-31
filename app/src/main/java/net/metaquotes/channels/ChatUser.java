package net.metaquotes.channels;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatUser {
    public static final int CHAT_PERMISSION_FLAG_ADMIN = 4;
    public static final int CHAT_PERMISSION_FLAG_MODERATE = 2;
    public static final int CHAT_PERMISSION_FLAG_WRITE = 1;
    public static final int CHAT_USER_ROLE_ADMIN = 7;
    public static final int CHAT_USER_ROLE_INVITED = 1;
    public static final int CHAT_USER_ROLE_MODERATOR = 3;
    public static final int CHAT_USER_ROLE_NONE = 0;
    private static final long F_BANNED = 1;
    private static final int[][] _sColors = {new int[]{-1273801, -408524}, new int[]{-1484027, -876526}, new int[]{-2337945, -1931937}, new int[]{-5046179, -690570}, new int[]{-7229909, -4203431}, new int[]{-14578382, -9714854}, new int[]{-13397558, -10702107}, new int[]{-9921808, -6959621}, new int[]{-14458202, -10314018}, new int[]{-8308572, -4881715}, new int[]{-10323290, -6771762}};
    private static MessageDigest _sDigest;
    public final String avatar;
    public final long flags;
    public final long id;
    public final String login;
    public final String name;

    public ChatUser(long j, String str, String str2, String str3, long j2) {
        this.id = j;
        this.login = str;
        this.name = str2;
        this.avatar = str3;
        this.flags = j2;
    }

    public static int[] generateAvatar(String str) {
        int[][] iArr = _sColors;
        return iArr[generateAvatarId(str) % iArr.length];
    }

    private static int generateAvatarId(String str) {
        if (str == null) {
            return 0;
        }
        try {
            if (_sDigest == null) {
                _sDigest = MessageDigest.getInstance("MD5");
            }
            _sDigest.reset();
            _sDigest.update(str.getBytes());
            byte[] digest = _sDigest.digest();
            if (digest != null && digest.length > 0) {
                return (digest[0] + 128) % _sColors.length;
            }
        } catch (NullPointerException | NoSuchAlgorithmException unused) {
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ChatUser chatUser = (ChatUser) obj;
            if (this.id == chatUser.id && this.flags == chatUser.flags && Objects.equals(this.login, chatUser.login) && Objects.equals(this.name, chatUser.name) && Objects.equals(this.avatar, chatUser.avatar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.id), this.login, this.name, this.avatar, Long.valueOf(this.flags));
    }

    public boolean isBanned() {
        return (this.flags & F_BANNED) != 0;
    }
}
