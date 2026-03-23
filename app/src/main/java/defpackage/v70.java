package defpackage;

import android.content.Context;
import android.widget.Toast;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class v70 {
    private final Context a;
    private final o00 b;

    public v70(Context context, o00 o00Var) {
        this.a = context;
        this.b = o00Var;
    }

    public void a(String str) {
        if (str != null) {
            this.b.a(str);
            try {
                Toast.makeText(this.a, x12.J0, 1).show();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
