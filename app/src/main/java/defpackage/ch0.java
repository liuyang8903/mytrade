package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import net.metaquotes.channels.NativeAvatar;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.a2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ch0 extends fx0 {
    private final f11 a;
    private final a2 b;
    private final h81 c;

    public ch0(f11 f11Var, a2 a2Var, h81 h81Var) {
        this.a = f11Var;
        this.b = a2Var;
        this.c = h81Var;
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

    @Override // defpackage.fx0
    protected Class c() {
        return bh0.class;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.fx0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void d(bh0 bh0Var) {
        if (TextUtils.isEmpty(bh0Var.c()) && f(bh0Var.a(), bh0Var.b(), true)) {
            return;
        }
        try {
            if (TextUtils.isEmpty(bh0Var.c())) {
                f(bh0Var.a(), bh0Var.b(), false);
                return;
            }
            Bitmap a = this.a.a(bh0Var.a(), bh0Var.c());
            if (a != null) {
                this.b.b(bh0Var.c(), null, a);
                Publisher.publish(1020, 0, 1, Long.valueOf(bh0Var.a()));
                Publisher.publish(1020, 2, 0, Long.valueOf(bh0Var.a()));
            }
        } catch (FileNotFoundException e) {
            this.c.a("Chat", "icon doesn't exist on server: \"" + bh0Var.c() + "\" [" + e.getMessage() + "]");
            this.b.b(bh0Var.c(), bh0Var.b(), null);
        } catch (IOException e2) {
            this.c.a("Chat", "unable to download icon: \"" + bh0Var.c() + "\" [" + e2.getMessage() + "]");
            this.b.b(bh0Var.c(), bh0Var.b(), null);
        }
    }
}
