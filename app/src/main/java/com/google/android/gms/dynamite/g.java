package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class g implements DynamiteModule.b {
    g() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0071b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0071b c0071b = new DynamiteModule.b.C0071b();
        c0071b.a = aVar.b(context, str);
        int i = 1;
        int a = aVar.a(context, str, true);
        c0071b.b = a;
        int i2 = c0071b.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                c0071b.c = i;
                return c0071b;
            }
        }
        if (i2 >= a) {
            i = -1;
        }
        c0071b.c = i;
        return c0071b;
    }
}
