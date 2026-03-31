package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class i31 extends g31 {
    public i31(Context context) {
        super(context);
    }

    @Override // m41.c
    public int a(int i) {
        return i == 0 ? R.string.period : R.string.apply_to;
    }

    @Override // m41.c
    public int getCount() {
        return 2;
    }

    @Override // m41.c
    public int getType(int i) {
        return i == 0 ? 1 : 4;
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
