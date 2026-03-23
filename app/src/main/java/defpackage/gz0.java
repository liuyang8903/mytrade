package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class gz0 extends xy0 {
    public gz0(Context context) {
        super(context);
    }

    @Override // d01.c
    public int a(int i) {
        return i != 0 ? i != 1 ? i != 2 ? R.string.objects_fill : R.string.senkou_span_b : R.string.kijun_sen : R.string.tenkan_sen;
    }

    @Override // d01.c
    public int getCount() {
        return 4;
    }

    @Override // d01.c
    public int getType(int i) {
        return i == 3 ? 7 : 1;
    }

    @Override // defpackage.xy0, d01.c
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

    @Override // defpackage.xy0
    protected void k(int i, Object obj, ByteBuffer byteBuffer) {
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        asIntBuffer.position(i);
        asIntBuffer.put(((Integer) obj).intValue());
    }

    @Override // defpackage.xy0
    public int l(int i, ByteBuffer byteBuffer) {
        IntBuffer asIntBuffer = byteBuffer.asIntBuffer();
        asIntBuffer.position(i);
        return asIntBuffer.get();
    }

    @Override // defpackage.xy0
    protected String r(int i, ByteBuffer byteBuffer) {
        return String.valueOf(l(i, byteBuffer));
    }
}
