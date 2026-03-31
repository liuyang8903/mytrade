package net.metaquotes.channels;

import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class NotificationsBase {
    private String a(String str) {
        if (str == null) {
            throw new NullPointerException("Notification base path can't be null.");
        }
        return str + "messages.dat";
    }

    private native boolean baseInitialize(String str);

    private native void baseShutdown();

    public final native boolean add(long j, long j2, String str, String str2, String str3);

    public native boolean addEnrichment(long j, String str, String str2, String str3, String str4, String str5, byte[] bArr, int i, int i2);

    public boolean b(String str) {
        try {
            return baseInitialize(a(str));
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    public void c() {
        baseShutdown();
    }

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
