package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class jd0 {
    public static String a(ChatDialog chatDialog) {
        return (chatDialog == null || TextUtils.isEmpty(chatDialog.name)) ? "" : chatDialog.name;
    }

    public static String b(Resources resources) {
        if (resources == null) {
            return null;
        }
        return new String(Character.toChars(128193)) + " " + resources.getString(x12.z);
    }

    public static String c(Resources resources) {
        if (resources == null) {
            return null;
        }
        return new String(Character.toChars(128247)) + " " + resources.getString(x12.C);
    }

    public static String d(Resources resources) {
        if (resources == null) {
            return null;
        }
        return new String(Character.toChars(127909)) + " " + resources.getString(x12.A0);
    }

    public static String e(ChatDialog chatDialog, Resources resources) {
        if (resources == null) {
            return "";
        }
        if ((chatDialog.titleMessageFlags & 8) != 0) {
            short s = chatDialog.titleMime;
            return s == 1 ? c(resources) : s == 2 ? d(resources) : b(resources);
        }
        String str = chatDialog.titleMessage;
        return str != null ? str.trim() : chatDialog.type == 3 ? chatDialog.description : "";
    }

    public static String f(d2 d2Var, ChatDialog chatDialog, Context context) {
        short s = chatDialog.type;
        if ((s == 3 || s == 2) && context != null) {
            return context.getString(x12.z0, String.valueOf(chatDialog.totalUsers));
        }
        String M = d2Var.M(chatDialog.id);
        if (TextUtils.isEmpty(M)) {
            return null;
        }
        return M;
    }
}
