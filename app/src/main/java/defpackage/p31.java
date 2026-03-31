package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class p31 extends g31 {
    public p31(Context context) {
        super(context);
    }

    @Override // m41.c
    public int a(int i) {
        return i != 0 ? i != 1 ? i != 2 ? R.string.objects_fill : R.string.senkou_span_b : R.string.kijun_sen : R.string.tenkan_sen;
    }

    @Override // m41.c
    public int getCount() {
        return 4;
    }

    @Override // m41.c
    public int getType(int i) {
        return i == 3 ? 7 : 1;
    }

    @Override // defpackage.g31, m41.c
    public String j(Context context, int i) {
        if (i == 0) {
            return "Tenkan-sen";
        }
        if (i == 1) {
            return "Kijun-sen";
        }
        if (i == 2) {
            return "Up kumo";
        }
        if (i == 3) {
            return "Down kumo";
        }
        if (i != 4) {
            return null;
        }
        return "Chikou Span";
    }

    @Override // defpackage.g31
    protected void k(int i, Object obj, ByteBuffer byteBuffer) {
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        asIntBuffer.position(i);
        asIntBuffer.put(((Integer) obj).intValue());
    }

    @Override // defpackage.g31
    public int l(int i, ByteBuffer byteBuffer) {
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        asIntBuffer.position(i);
        return asIntBuffer.get();
    }

    @Override // defpackage.g31
    protected String r(int i, ByteBuffer byteBuffer) {
        return String.valueOf(l(i, byteBuffer));
    }
}
