package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class d implements DynamiteModule.b {
    d() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0065b a(Context context, String str, DynamiteModule.b.a aVar) {
        DynamiteModule.b.C0065b c0065b = new DynamiteModule.b.C0065b();
        int a = aVar.a(context, str, true);
        c0065b.b = a;
        if (a != 0) {
            c0065b.c = 1;
            return c0065b;
        }
        int b = aVar.b(context, str);
        c0065b.a = b;
        if (b != 0) {
            c0065b.c = -1;
        }
        return c0065b;
    }
}
