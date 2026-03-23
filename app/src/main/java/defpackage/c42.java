package defpackage;

import android.app.RemoteInput;
import android.content.Intent;
import android.os.Bundle;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class c42 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a {
        static void a(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        public static RemoteInput b(c42 c42Var) {
            throw null;
        }

        static Bundle c(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    static RemoteInput a(c42 c42Var) {
        return a.b(c42Var);
    }

    static RemoteInput[] b(c42[] c42VarArr) {
        if (c42VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[c42VarArr.length];
        for (int i = 0; i < c42VarArr.length; i++) {
            c42 c42Var = c42VarArr[i];
            remoteInputArr[i] = a(null);
        }
        return remoteInputArr;
    }
}
