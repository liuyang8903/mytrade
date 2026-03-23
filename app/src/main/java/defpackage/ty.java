package defpackage;

import android.text.TextUtils;
import defpackage.qi0;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ty {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[qi0.a.values().length];
            a = iArr;
            try {
                iArr[qi0.a.ADMIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[qi0.a.MODERATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[qi0.a.WRITER.ordinal()] = 3;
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

    public static int c(qi0 qi0Var) {
        int i = a.a[qi0Var.b().ordinal()];
        if (i == 1) {
            return 7;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public static int d(qi0.a aVar) {
        int i = a.a[aVar.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? x12.L1 : x12.M1 : x12.K1 : x12.J1;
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
