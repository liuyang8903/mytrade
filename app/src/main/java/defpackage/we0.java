package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import net.metaquotes.channels.NativeAvatar;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.z1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class we0 extends bt0 {
    private final sw0 a;
    private final z1 b;
    private final n31 c;

    public we0(sw0 sw0Var, z1 z1Var, n31 n31Var) {
        this.a = sw0Var;
        this.b = z1Var;
        this.c = n31Var;
    }

    private boolean f(long j, byte[] bArr, boolean z) {
        Bitmap bitmap;
        int avatar = NativeAvatar.getAvatar(j, bArr, z, null);
        if (avatar < 0) {
            return false;
        }
        byte[] bArr2 = avatar == 0 ? null : new byte[avatar];
        if (bArr2 == null) {
            bitmap = null;
        } else {
            if (NativeAvatar.getAvatar(j, bArr, z, bArr2) < 0) {
                return false;
            }
            bitmap = BitmapFactory.decodeStream(new ByteArrayInputStream(bArr2));
        }
        this.b.b(null, bArr, bitmap);
        Publisher.publish(1020, 2, 0, Long.valueOf(j));
        return true;
    }

    @Override // defpackage.bt0
    protected Class c() {
        return ve0.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.bt0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void d(ve0 ve0Var) {
        if (TextUtils.isEmpty(ve0Var.c()) && f(ve0Var.a(), ve0Var.b(), true)) {
            return;
        }
        try {
            if (TextUtils.isEmpty(ve0Var.c())) {
                f(ve0Var.a(), ve0Var.b(), false);
                return;
            }
            Bitmap a = this.a.a(ve0Var.a(), ve0Var.c());
            if (a != null) {
                this.b.b(ve0Var.c(), null, a);
                Publisher.publish(1020, 0, 1, Long.valueOf(ve0Var.a()));
                Publisher.publish(1020, 2, 0, Long.valueOf(ve0Var.a()));
            }
        } catch (FileNotFoundException e) {
            this.c.a("Chat", "icon doesn't exist on server: \"" + ve0Var.c() + "\" [" + e.getMessage() + "]");
            this.b.b(ve0Var.c(), ve0Var.b(), null);
        } catch (IOException e2) {
            this.c.a("Chat", "unable to download icon: \"" + ve0Var.c() + "\" [" + e2.getMessage() + "]");
            this.b.b(ve0Var.c(), ve0Var.b(), null);
        }
    }
}
