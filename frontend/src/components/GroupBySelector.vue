<template>
  <div class="row items-center q-gutter-sm">
    <div class="selector-label">Raggruppa per</div>

    <button
      v-for="field in FIELDS"
      :key="field.key"
      type="button"
      class="field-chip"
      :class="{ selected: isSelected(field.key) }"
      @click="toggle(field.key)"
    >
      <span v-if="isSelected(field.key)" class="field-order">{{ positionOf(field.key) }}</span>
      <q-icon v-else :name="field.icon" size="16px" />
      {{ field.label }}
    </button>

    <q-space />

    <q-btn
      v-if="modelValue.length"
      flat
      dense
      no-caps
      color="grey-7"
      icon="restart_alt"
      label="Reset"
      @click="emit('update:modelValue', [])"
    />
  </div>
</template>

<script setup>
const FIELDS = [
  { key: 'project', label: 'Project', icon: 'folder_open' },
  { key: 'employee', label: 'Employee', icon: 'person_outline' },
  { key: 'date', label: 'Date', icon: 'calendar_today' }
]

const props = defineProps({
  // campi selezionati, nell'ordine in cui sono stati scelti
  modelValue: { type: Array, required: true }
})

const emit = defineEmits(['update:modelValue'])

const isSelected = (key) => props.modelValue.includes(key)

const positionOf = (key) => props.modelValue.indexOf(key) + 1

// Se il campo non è selezionato lo aggiunge in fondo, altrimenti lo rimuove
const toggle = (key) => {
  const next = isSelected(key)
    ? props.modelValue.filter((k) => k !== key)
    : [...props.modelValue, key]
  emit('update:modelValue', next)
}
</script>

<style scoped>
.selector-label {
  font-size: 13px;
  font-weight: 500;
  color: #6b7280;
  margin-right: 4px;
  white-space: nowrap;
}

.field-chip {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  height: 34px;
  padding: 0 14px;
  border: 1px solid #e2e5ec;
  border-radius: 999px;
  background: #fff;
  color: #374151;
  font: inherit;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.15s, border-color 0.15s, color 0.15s;
}

.field-chip:hover {
  border-color: #c7cede;
  background: #f9fafc;
}

.field-chip.selected {
  border-color: #b9ccff;
  background: #eef3ff;
  color: #2f5bd3;
}

.field-order {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 18px;
  height: 18px;
  border-radius: 50%;
  background: #2f5bd3;
  color: #fff;
  font-size: 11px;
  font-weight: 700;
}
</style>
