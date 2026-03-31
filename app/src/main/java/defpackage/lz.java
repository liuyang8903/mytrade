package defpackage;

import android.text.TextUtils;
import defpackage.dl0;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class lz {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[dl0.a.values().length];
            a = iArr;
            try {
                iArr[dl0.a.ADMIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[dl0.a.MODERATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[dl0.a.WRITER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private static String a(ChatUser chatUser, String str, int i) {
        if (i >= chatUser.name.length()) {
            return str;
        }
        char charAt = chatUser.name.charAt(i);
        if (!Character.isHighSurrogate(charAt) || i + 1 >= chatUser.name.length()) {
            return str + charAt;
        }
        return str + chatUser.name.substring(i, i + 2);
    }

    public static String b(ChatUser chatUser) {
        return chatUser != null ? TextUtils.isEmpty(chatUser.name) ? chatUser.login : chatUser.name : "?";
    }

    public static int c(dl0 dl0Var) {
        int i = a.a[dl0Var.b().ordinal()];
        if (i == 1) {
            return 7;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public static int d(dl0.a aVar) {
        int i = a.a[aVar.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? hb2.L1 : hb2.M1 : hb2.K1 : hb2.J1;
    }

    public static String e(ChatUser chatUser) {
        if (chatUser == null || TextUtils.isEmpty(chatUser.name)) {
            return "??";
        }
        String a2 = a(chatUser, "", 0);
        int indexOf = chatUser.name.indexOf(32);
        return indexOf > 0 ? a(chatUser, a2, indexOf + 1) : a2;
    }
}
