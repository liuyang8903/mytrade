package okio.internal;

import defpackage.b83;
import defpackage.bw0;
import defpackage.ed2;
import defpackage.gd2;
import defpackage.x91;
import java.io.IOException;
import okio.BufferedSource;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes2.dex */
final class ZipFilesKt$readEntry$1 extends x91 implements bw0 {
    final /* synthetic */ gd2 $compressedSize;
    final /* synthetic */ ed2 $hasZip64Extra;
    final /* synthetic */ gd2 $offset;
    final /* synthetic */ long $requiredZip64ExtraSize;
    final /* synthetic */ gd2 $size;
    final /* synthetic */ BufferedSource $this_readEntry;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ZipFilesKt$readEntry$1(ed2 ed2Var, long j, gd2 gd2Var, BufferedSource bufferedSource, gd2 gd2Var2, gd2 gd2Var3) {
        super(2);
        this.$hasZip64Extra = ed2Var;
        this.$requiredZip64ExtraSize = j;
        this.$size = gd2Var;
        this.$this_readEntry = bufferedSource;
        this.$compressedSize = gd2Var2;
        this.$offset = gd2Var3;
    }

    @Override // defpackage.bw0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
        return b83.a;
    }

    public final void invoke(int i, long j) {
        if (i == 1) {
            ed2 ed2Var = this.$hasZip64Extra;
            if (ed2Var.m) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            ed2Var.m = true;
            if (j < this.$requiredZip64ExtraSize) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            gd2 gd2Var = this.$size;
            long j2 = gd2Var.m;
            if (j2 == 4294967295L) {
                j2 = this.$this_readEntry.readLongLe();
            }
            gd2Var.m = j2;
            gd2 gd2Var2 = this.$compressedSize;
            gd2Var2.m = gd2Var2.m == 4294967295L ? this.$this_readEntry.readLongLe() : 0L;
            gd2 gd2Var3 = this.$offset;
            gd2Var3.m = gd2Var3.m == 4294967295L ? this.$this_readEntry.readLongLe() : 0L;
        }
    }
}
