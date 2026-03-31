package defpackage;

import android.content.Context;
import android.widget.Toast;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class a90 {
    private final Context a;
    private final h10 b;

    public a90(Context context, h10 h10Var) {
        this.a = context;
        this.b = h10Var;
    }

    public void a(String str) {
        if (str != null) {
            this.b.a(str);
            try {
                Toast.makeText(this.a, hb2.J0, 1).show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
