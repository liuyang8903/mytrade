package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayInputStream;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.NativeAvatar;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class mm {
    public static fb a(Context context, d2 d2Var, ChatDialog chatDialog) {
        if (chatDialog == null) {
            return new fb(context, "", "", null);
        }
        Bitmap Y = d2Var.Y(chatDialog, true);
        String a = jd0.a(chatDialog);
        fb fbVar = new fb(context, ns2.b(a), a, Y);
        if (chatDialog.type != 1) {
            fbVar.c();
        }
        return fbVar;
    }

    public static fb b(Context context, d2 d2Var, ChatUser chatUser) {
        if (chatUser == null) {
            return new fb(context, "", "", null);
        }
        return new fb(context, ty.e(chatUser), ty.b(chatUser), d2Var.Z(chatUser, true));
    }

    public static synchronized Bitmap c(d2 d2Var, ChatDialog chatDialog) {
        synchronized (mm.class) {
            Bitmap bitmap = null;
            if (chatDialog != null) {
                try {
                    byte[] bArr = chatDialog.avatarHash;
                    if (bArr != null) {
                        int avatar = NativeAvatar.getAvatar(chatDialog.id, bArr, true, null);
                        if (avatar < 0) {
                            return null;
                        }
                        byte[] bArr2 = avatar == 0 ? null : new byte[avatar];
                        if (bArr2 != null) {
                            if (NativeAvatar.getAvatar(chatDialog.id, chatDialog.avatarHash, true, bArr2) < 0) {
                                return null;
                            }
                            bitmap = BitmapFactory.decodeStream(new ByteArrayInputStream(bArr2));
                        }
                        if (bitmap != null) {
                            d2Var.q(chatDialog, bitmap);
                        }
                        return bitmap;
                    }
                } finally {
                }
            }
            return null;
        }
    }
}
