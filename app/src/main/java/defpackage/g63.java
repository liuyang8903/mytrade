package defpackage;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.text.TextUtils;
import android.util.Log;
import defpackage.ys0;
import java.io.IOException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class g63 extends f63 {
    private static Typeface o(String str) {
        Typeface create = Typeface.create(str, 0);
        Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
        if (create == null || create.equals(create2)) {
            return null;
        }
        return create;
    }

    @Override // defpackage.f63
    protected Font m(ys0.b bVar) {
        Typeface o;
        Font j;
        String c = bVar.c();
        if (c == null || (o = o(c)) == null || (j = a63.j(o)) == null) {
            return null;
        }
        if (TextUtils.isEmpty(bVar.f())) {
            return j;
        }
        try {
            return new Font.Builder(j).setFontVariationSettings(bVar.f()).build();
        } catch (IOException unused) {
            Log.e("TypefaceCompatApi31Impl", "Failed to clone Font instance. Fall back to provider font.");
            return null;
        }
    }
}
