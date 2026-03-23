package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.f0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class rv0 {
    public static final f0.c a(Context context, ui1 ui1Var) {
        v11.e(context, "context");
        v11.e(ui1Var, "navBackStackEntry");
        return b(context, ui1Var.i());
    }

    public static final f0.c b(Context context, f0.c cVar) {
        v11.e(context, "context");
        v11.e(cVar, "delegateFactory");
        while (context instanceof ContextWrapper) {
            if (context instanceof ComponentActivity) {
                f0.c d = qv0.d((ComponentActivity) context, cVar);
                v11.d(d, "createInternal(\n        … */ delegateFactory\n    )");
                return d;
            }
            context = ((ContextWrapper) context).getBaseContext();
            v11.d(context, "ctx.baseContext");
        }
        throw new IllegalStateException("Expected an activity context for creating a HiltViewModelFactory but instead found: " + context);
    }
}
