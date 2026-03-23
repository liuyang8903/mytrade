package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class f01 extends xy0 {
    public f01(Context context) {
        super(context);
    }

    @Override // d01.c
    public int a(int i) {
        return i != 1 ? R.string.period : R.string.apply_to;
    }

    @Override // d01.c
    public int getCount() {
        return 2;
    }

    @Override // d01.c
    public int getType(int i) {
        return i != 1 ? 1 : 4;
    }

    @Override // defpackage.xy0
    public void k(int i, Object obj, ByteBuffer byteBuffer) {
        byteBuffer.asIntBuffer().put(((Integer) obj).intValue());
    }

    @Override // defpackage.xy0
    public String r(int i, ByteBuffer byteBuffer) {
        return String.valueOf(byteBuffer.asIntBuffer().get());
    }
}
