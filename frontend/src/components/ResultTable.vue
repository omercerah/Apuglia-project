<template>
  <q-table
    flat
    class="result-table"
    :rows="tableRows"
    :columns="tableColumns"
    row-key="key"
    :loading="loading"
    :pagination="{ rowsPerPage: 0 }"
    hide-pagination
  >
    <!--
      :key con il nome della colonna: quando cambia l'ordine delle colonne la cella viene ricreata
      invece di essere riutilizzata con il contenuto di un'altra colonna.
    -->
    <template #body-cell-project="props">
      <q-td :key="props.col.name" :props="props">
        <span class="project-dot" :style="{ backgroundColor: projectColor(props.row.project) }" />
        {{ props.value }}
      </q-td>
    </template>

    <template #body-cell-employee="props">
      <q-td :key="props.col.name" :props="props">
        <span class="avatar">{{ props.value?.charAt(0) }}</span>
        {{ props.value }}
      </q-td>
    </template>

    <template #body-cell-date="props">
      <q-td :key="props.col.name" :props="props" class="text-grey-8">{{ props.value }}</q-td>
    </template>

    <template #body-cell-hours="props">
      <q-td :key="props.col.name" :props="props">
        <span class="hours">{{ props.value }}</span>
        <span class="hours-unit">h</span>
      </q-td>
    </template>

    <template #bottom-row>
      <q-tr class="total-row">
        <q-td :colspan="tableColumns.length - 1">Totale</q-td>
        <q-td class="text-right">
          <span class="hours">{{ totalHours }}</span>
          <span class="hours-unit">h</span>
        </q-td>
      </q-tr>
    </template>

    <template #no-data>
      <div class="full-width row flex-center q-pa-lg text-grey-7">Nessun dato</div>
    </template>
  </q-table>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  columns: { type: Array, required: true },
  rows: { type: Array, required: true },
  loading: { type: Boolean, default: false }
})

const COLUMN_DEFINITIONS = {
  project: { label: 'Project', align: 'left', field: (row) => row.project?.name },
  employee: { label: 'Employee', align: 'left', field: (row) => row.employee?.name },
  date: { label: 'Date', align: 'left', field: (row) => row.date, format: (value) => formatDate(value) },
  hours: { label: 'Hours', align: 'right', field: (row) => row.hours }
}

const PROJECT_COLORS = ['#4f7cff', '#ff8a4c', '#22a06b', '#a855f7', '#e5484d', '#0ea5e9']

// L'ordine delle colonne arriva dal backend e segue l'ordine di scelta dei campi
const tableColumns = computed(() =>
  props.columns.map((name) => ({ name, ...COLUMN_DEFINITIONS[name] }))
)

// L'ordine delle righe arriva già corretto dal backend: nessun ordinamento lato client
const tableRows = computed(() =>
  props.rows.map((row, index) => ({ key: index, ...row }))
)

const totalHours = computed(() => props.rows.reduce((sum, row) => sum + row.hours, 0))

const projectColor = (project) => PROJECT_COLORS[(project.id - 1) % PROJECT_COLORS.length]

const MONTHS = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec']

// "2021-08-27" -> "27 Aug 2021" (la data è già nel giorno locale, calcolato dal backend)
const formatDate = (isoDate) => {
  if (!isoDate) return ''
  const [year, month, day] = isoDate.split('-')
  return `${day} ${MONTHS[Number(month) - 1]} ${year}`
}
</script>

<style scoped>
.result-table :deep(thead th) {
  font-size: 12px;
  font-weight: 600;
  color: #6b7280;
  text-transform: uppercase;
  letter-spacing: 0.04em;
  background: #fafbfd;
}

.result-table :deep(tbody td) {
  font-size: 14px;
  height: 52px;
}

.result-table :deep(tbody tr:not(.total-row):hover) {
  background: #f7f9ff;
}

.project-dot {
  display: inline-block;
  width: 8px;
  height: 8px;
  border-radius: 50%;
  margin-right: 10px;
  vertical-align: middle;
}

.avatar {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 26px;
  height: 26px;
  margin-right: 10px;
  border-radius: 50%;
  background: #eef1f6;
  color: #4b5563;
  font-size: 12px;
  font-weight: 600;
}

.hours {
  font-weight: 600;
  font-variant-numeric: tabular-nums;
}

.hours-unit {
  margin-left: 2px;
  color: #9ca3af;
  font-size: 12px;
}

.total-row td {
  font-weight: 600;
  background: #fafbfd;
  border-top: 1px solid #e5e7eb;
}
</style>
