package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.ByteArrayInputStream;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.NativeAvatar;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class en {
    public static jb a(Context context, e2 e2Var, ChatDialog chatDialog) {
        if (chatDialog == null) {
            return new jb(context, "", "", null);
        }
        Bitmap Y = e2Var.Y(chatDialog, true);
        String a = lf0.a(chatDialog);
        jb jbVar = new jb(context, g53.b(a), a, Y);
        if (chatDialog.type != 1) {
            jbVar.c();
        }
        return jbVar;
    }

    public static jb b(Context context, e2 e2Var, ChatUser chatUser) {
        if (chatUser == null) {
            return new jb(context, "", "", null);
        }
        return new jb(context, lz.e(chatUser), lz.b(chatUser), e2Var.Z(chatUser, true));
    }

    public static synchronized Bitmap c(e2 e2Var, ChatDialog chatDialog) {
        synchronized (en.class) {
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
                            e2Var.q(chatDialog, bitmap);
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
