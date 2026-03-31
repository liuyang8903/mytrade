package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class rp2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a implements b32 {
        final /* synthetic */ float[] a;
        final /* synthetic */ Matrix b;

        a(float[] fArr, Matrix matrix) {
            this.a = fArr;
            this.b = matrix;
        }

        @Override // defpackage.b32
        public final long a(float f, float f2) {
            float[] fArr = this.a;
            fArr[0] = f;
            fArr[1] = f2;
            this.b.mapPoints(fArr);
            float[] fArr2 = this.a;
            return br0.b(fArr2[0], fArr2[1]);
        }
    }

    private static final void a(Path path, List list) {
        path.rewind();
        int size = list.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            na0 na0Var = (na0) list.get(i);
            if (z) {
                path.moveTo(na0Var.b(), na0Var.c());
                z = false;
            }
            path.cubicTo(na0Var.f(), na0Var.g(), na0Var.h(), na0Var.i(), na0Var.d(), na0Var.e());
        }
        path.close();
    }

    public static final Path b(lm1 lm1Var, float f, Path path) {
        k61.e(lm1Var, "<this>");
        k61.e(path, "path");
        a(path, lm1Var.a(f));
        return path;
    }

    public static final dg2 c(dg2 dg2Var, Matrix matrix) {
        k61.e(dg2Var, "<this>");
        k61.e(matrix, "matrix");
        return dg2Var.h(new a(new float[2], matrix));
    }
}
