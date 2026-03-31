package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class wk {
    private static final String[] a = {"Run Start", "Open Tradays", "Open Platform 5", "Chats Updated", "Chat Channel Message Read", "Chat Group Message Sent", "Chat Channel Message Sent", "Chat Group Message Read", "Chat Message Sent", "Chat Message Read"};

    public static xk a(String str) {
        return b(str, a) ? new hl(str) : new al(str);
    }

    private static boolean b(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }
}
