package net.metaquotes.channels;

import android.content.res.Resources;
import defpackage.oi0;
import defpackage.sb;
import defpackage.v11;
import java.util.ArrayList;
import java.util.List;
import net.metaquotes.channels.w;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class x {
    public final List a(List list, d2 d2Var, sb sbVar, Resources resources) {
        w d;
        v11.e(list, "items");
        v11.e(d2Var, "mql5Chat");
        v11.e(sbVar, "bannedUsers");
        v11.e(resources, "resources");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ChatDialog) {
                d = b((ChatDialog) obj, d2Var, sbVar, resources);
            } else if (obj instanceof PushDialogItem) {
                d = c((PushDialogItem) obj);
            } else {
                if (!(obj instanceof oi0)) {
                    throw new IllegalArgumentException("Unsupported item type: " + obj.getClass());
                }
                d = d((oi0) obj);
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
    public final net.metaquotes.channels.w.a b(net.metaquotes.channels.ChatDialog r10, net.metaquotes.channels.d2 r11, defpackage.sb r12, android.content.res.Resources r13) {
        /*
            r9 = this;
            java.lang.String r0 = "dialog"
            defpackage.v11.e(r10, r0)
            java.lang.String r0 = "mql5Chat"
            defpackage.v11.e(r11, r0)
            java.lang.String r0 = "bannedUsers"
            defpackage.v11.e(r12, r0)
            java.lang.String r0 = "resources"
            defpackage.v11.e(r13, r0)
            long r0 = r10.titleUser
            net.metaquotes.channels.ChatUser r0 = r11.l1(r0)
            java.lang.String r1 = r10.name
            r2 = 0
            if (r1 == 0) goto L2a
            boolean r1 = defpackage.yi2.O(r1)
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
            java.lang.String r6 = defpackage.jd0.e(r10, r13)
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
        throw new UnsupportedOperationException("Method not decompiled: net.metaquotes.channels.x.b(net.metaquotes.channels.ChatDialog, net.metaquotes.channels.d2, sb, android.content.res.Resources):net.metaquotes.channels.w$a");
    }

    public final w.b c(PushDialogItem pushDialogItem) {
        v11.e(pushDialogItem, "dialog");
        String title = pushDialogItem.getTitle();
        v11.d(title, "getTitle(...)");
        String group = pushDialogItem.getGroup();
        v11.d(group, "getGroup(...)");
        String category = pushDialogItem.getCategory();
        v11.d(category, "getCategory(...)");
        LastMessage lastMessage = pushDialogItem.getLastMessage();
        v11.d(lastMessage, "getLastMessage(...)");
        return new w.b(title, group, category, lastMessage);
    }

    public final w.c d(oi0 oi0Var) {
        v11.e(oi0Var, "entity");
        return new w.c(oi0Var.a());
    }
}
