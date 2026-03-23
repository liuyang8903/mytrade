package defpackage;

import net.metaquotes.channels.ChatDialog;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class xt {
    public static String a(ChatDialog chatDialog, String str) {
        if (!chatDialog.isChannel()) {
            if (chatDialog.isGroup()) {
                return "messages/" + ov0.a(yh.a(chatDialog.getId()));
            }
            return "users/" + str + "/messages";
        }
        String inviteLink = chatDialog.getInviteLink();
        if (inviteLink == null || inviteLink.isEmpty()) {
            return "channels/" + ov0.a(yh.a(chatDialog.getId()));
        }
        return "channels/" + inviteLink;
    }
}
