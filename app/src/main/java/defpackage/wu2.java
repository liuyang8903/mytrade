package defpackage;

import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.PushDialogItem;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class wu2 {
    private final d2 a;
    private final NotificationsBase b;

    public wu2(d2 d2Var, NotificationsBase notificationsBase) {
        this.a = d2Var;
        this.b = notificationsBase;
    }

    public final int a() {
        int k1 = (int) this.a.k1((short) 0);
        for (PushDialogItem pushDialogItem : this.b.getAllGroups()) {
            if (pushDialogItem != null && this.b.getUnreadCount(pushDialogItem.getGroup()) > 0) {
                k1++;
            }
        }
        return k1;
    }
}
