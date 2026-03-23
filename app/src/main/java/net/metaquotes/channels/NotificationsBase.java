package net.metaquotes.channels;

import defpackage.cm0;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class NotificationsBase {
    public NotificationsBase(cm0 cm0Var) {
        b(a(cm0Var));
    }

    private String a(cm0 cm0Var) {
        String a = cm0Var.a();
        if (a == null) {
            throw new NullPointerException("Notification base path can't be null.");
        }
        return a + "messages.dat";
    }

    private boolean b(String str) {
        try {
            return baseInitialize(str);
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    private native boolean baseInitialize(String str);

    private native void baseShutdown();

    public final native boolean add(long j, long j2, String str, String str2, String str3);

    public native boolean addEnrichment(long j, String str, String str2, String str3, String str4, String str5, byte[] bArr, int i, int i2);

    public final native boolean delete(long j);

    public final native void deleteAll();

    public final native void deleteAllInGroup(String str);

    public final native void filter(String str);

    public final native int filteredCount();

    public native PushDialogItem[] getAllGroups();

    public final native PushMessage getById(long j);

    public final native PushMessage getByPosition(int i, String str);

    public final native int getCountInGroup(String str);

    public final native PushMessage getFiltered(int i);

    public native PushDialogItem getGroup(String str);

    public final native PushMessage getLastMessage(String str);

    public final native int getUnreadCount(String str);

    public final native void markCategoryAsRead(String str);

    public native void markMessageAsRead(long j);

    public native boolean searchGroups(String str, List<PushDialogItem> list);

    public native boolean searchMessages(String str, List<PushDialogItem> list);

    public final native int total();
}
