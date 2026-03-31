package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class g implements DynamiteModule.b {
    g() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0065b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0065b c0065b = new DynamiteModule.b.C0065b();
        c0065b.a = aVar.b(context, str);
        int i = 1;
        int a = aVar.a(context, str, true);
        c0065b.b = a;
        int i2 = c0065b.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                c0065b.c = i;
                return c0065b;
            }
        }
        if (i2 >= a) {
            i = -1;
        }
        c0065b.c = i;
        return c0065b;
    }
}
