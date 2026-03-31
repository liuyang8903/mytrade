package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class p41 extends g31 {
    public p41(Context context) {
        super(context);
    }

    @Override // m41.c
    public int a(int i) {
        return R.string.period;
    }

    @Override // m41.c
    public int getCount() {
        return 1;
    }

    @Override // m41.c
    public int getType(int i) {
        return 1;
    }

    @Override // defpackage.g31, m41.c
    public String j(Context context, int i) {
        return i == 0 ? context.getString(R.string.rvi_style) : context.getString(R.string.signal_line_style);
    }

    @Override // defpackage.g31
    public void k(int i, Object obj, ByteBuffer byteBuffer) {
        byteBuffer.asIntBuffer().put(((Integer) obj).intValue());
    }

    @Override // defpackage.g31
    public String r(int i, ByteBuffer byteBuffer) {
        return String.valueOf(byteBuffer.asIntBuffer().get());
    }
}
