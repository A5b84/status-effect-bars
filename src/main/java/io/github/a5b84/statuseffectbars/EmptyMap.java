package io.github.a5b84.statuseffectbars;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jspecify.annotations.Nullable;

/**
 * Empty map that, unlike maps returned by {@link Map#of()}, supports removal operations (which have
 * no effect) without throwing.
 */
public class EmptyMap<K, V> implements Map<K, V> {

  private static final EmptyMap<Void, Void> INSTANCE = new EmptyMap<>();

  @SuppressWarnings("unchecked")
  public static <K, V> EmptyMap<K, V> get() {
    return (EmptyMap<K, V>) INSTANCE;
  }

  private EmptyMap() {}

  @Override
  public int size() {
    return 0;
  }

  @Override
  public boolean isEmpty() {
    return true;
  }

  @Override
  public boolean containsKey(Object key) {
    return false;
  }

  @Override
  public boolean containsValue(Object value) {
    return false;
  }

  @Override
  public @Nullable V get(Object key) {
    return null;
  }

  @Override
  public @Nullable V put(K key, V value) {
    throw new UnsupportedOperationException();
  }

  @Override
  public @Nullable V remove(Object key) {
    return null;
  }

  @Override
  public void putAll(Map<? extends K, ? extends V> m) {
    throw new UnsupportedOperationException();
  }

  @Override
  public void clear() {}

  @Override
  public Set<K> keySet() {
    return Set.of();
  }

  @Override
  public Collection<V> values() {
    return List.of();
  }

  @Override
  public Set<Entry<K, V>> entrySet() {
    return Set.of();
  }
}
