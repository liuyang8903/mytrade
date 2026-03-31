package net.metaquotes.metatrader4.ui.settings;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class d {
    private final long a;
    private final int b;
    private final List c;

    public d(long j, int i, List list) {
        this.a = j;
        this.b = i;
        this.c = list == null ? new ArrayList() : list;
    }

    public long a() {
        return this.a;
    }

    public List b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }
}
