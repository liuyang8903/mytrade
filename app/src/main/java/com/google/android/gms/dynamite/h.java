package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class h implements DynamiteModule.b {
    h() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.b
    public final DynamiteModule.b.C0065b a(Context context, String str, DynamiteModule.b.a aVar) {
        int a;
        DynamiteModule.b.C0065b c0065b = new DynamiteModule.b.C0065b();
        int b = aVar.b(context, str);
        c0065b.a = b;
        int i = 1;
        int i2 = 0;
        if (b != 0) {
            a = aVar.a(context, str, false);
            c0065b.b = a;
        } else {
            a = aVar.a(context, str, true);
            c0065b.b = a;
        }
        int i3 = c0065b.a;
        if (i3 != 0) {
            i2 = i3;
        } else if (a == 0) {
            i = 0;
            c0065b.c = i;
            return c0065b;
        }
        if (i2 >= a) {
            i = -1;
        }
        c0065b.c = i;
        return c0065b;
    }
}
