package defpackage;

import net.metaquotes.channels.NotificationsBase;
import net.metaquotes.channels.PushDialogItem;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class k83 {
    private final e2 a;
    private final NotificationsBase b;

    public k83(e2 e2Var, NotificationsBase notificationsBase) {
        this.a = e2Var;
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
