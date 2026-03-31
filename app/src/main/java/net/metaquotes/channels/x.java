package net.metaquotes.channels;

import android.content.res.Resources;
import defpackage.bl0;
import defpackage.j20;
import defpackage.k61;
import defpackage.wb;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.w;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class x {
    public final List a(List list, e2 e2Var, wb wbVar, Resources resources) {
        w d;
        k61.e(list, "items");
        k61.e(e2Var, "mql5Chat");
        k61.e(wbVar, "bannedUsers");
        k61.e(resources, "resources");
        List v0 = j20.v0(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : v0) {
            if (obj instanceof ChatDialog) {
                d = b((ChatDialog) obj, e2Var, wbVar, resources);
            } else if (obj instanceof PushDialogItem) {
                d = c((PushDialogItem) obj);
            } else {
                if (!(obj instanceof bl0)) {
                    throw new IllegalArgumentException("Unsupported item type: " + obj.getClass());
                }
                d = d((bl0) obj);
            }
            arrayList.add(d);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final net.metaquotes.channels.w.a b(net.metaquotes.channels.ChatDialog r10, net.metaquotes.channels.e2 r11, defpackage.wb r12, android.content.res.Resources r13) {
        /*
            r9 = this;
            java.lang.String r0 = "dialog"
            defpackage.k61.e(r10, r0)
            java.lang.String r0 = "mql5Chat"
            defpackage.k61.e(r11, r0)
            java.lang.String r0 = "bannedUsers"
            defpackage.k61.e(r12, r0)
            java.lang.String r0 = "resources"
            defpackage.k61.e(r13, r0)
            long r0 = r10.titleUser
            net.metaquotes.channels.ChatUser r0 = r11.l1(r0)
            java.lang.String r1 = r10.name
            r2 = 0
            if (r1 == 0) goto L2a
            boolean r1 = defpackage.vu2.W(r1)
            if (r1 == 0) goto L26
            goto L2a
        L26:
            java.lang.String r1 = r10.name
        L28:
            r4 = r1
            goto L30
        L2a:
            if (r0 == 0) goto L2f
            java.lang.String r1 = r0.name
            goto L28
        L2f:
            r4 = r2
        L30:
            boolean r5 = r12.c(r0)
            java.lang.String r6 = defpackage.lf0.e(r10, r13)
            long r12 = r10.titleUser
            net.metaquotes.channels.ChatUser r11 = r11.l1(r12)
            if (r11 == 0) goto L42
            java.lang.String r2 = r11.name
        L42:
            r7 = r2
            net.metaquotes.channels.w$a r3 = new net.metaquotes.channels.w$a
            r8 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.x.b(net.metaquotes.channels.ChatDialog, net.metaquotes.channels.e2, wb, android.content.res.Resources):net.metaquotes.channels.w$a");
    }

    public final w.b c(PushDialogItem pushDialogItem) {
        k61.e(pushDialogItem, "dialog");
        String title = pushDialogItem.getTitle();
        k61.d(title, "getTitle(...)");
        String group = pushDialogItem.getGroup();
        k61.d(group, "getGroup(...)");
        String category = pushDialogItem.getCategory();
        k61.d(category, "getCategory(...)");
        LastMessage lastMessage = pushDialogItem.getLastMessage();
        k61.d(lastMessage, "getLastMessage(...)");
        return new w.b(title, group, category, lastMessage);
    }

    public final w.c d(bl0 bl0Var) {
        k61.e(bl0Var, "entity");
        return new w.c(bl0Var.a());
    }
}
