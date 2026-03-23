package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ek {
    private static final String[] a = {"Run Start", "Open Tradays", "Open Platform 5", "Chats Updated", "Chat Channel Message Read", "Chat Group Message Sent", "Chat Channel Message Sent", "Chat Group Message Read", "Chat Message Sent", "Chat Message Read"};

    public static fk a(String str) {
        return b(str, a) ? new pk(str) : new ik(str);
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
