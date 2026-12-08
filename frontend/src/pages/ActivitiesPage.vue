<template>
  <q-page class="activities-page">
    <div class="page-container">
      <div class="page-header">
        <div class="text-h5 text-weight-bold">Ore lavorate</div>
        <div class="text-grey-7 q-mt-xs">
          Scegli uno o più campi per aggregare le ore: l'ordine di scelta decide l'ordine di colonne e righe.
        </div>
      </div>

      <q-card flat class="content-card">
        <q-card-section class="q-pa-md">
          <GroupBySelector v-model="groupBy" />
        </q-card-section>

        <q-separator color="grey-3" />

        <ResultTable :columns="columns" :rows="rows" :loading="loading" />
      </q-card>
    </div>
  </q-page>
</template>

<script setup>
import { ref, watch } from 'vue'
import { useQuasar } from 'quasar'
import GroupBySelector from 'components/GroupBySelector.vue'
import ResultTable from 'components/ResultTable.vue'
import { fetchActivities } from 'src/request/activitiesApi'

const $q = useQuasar()

const groupBy = ref([])
const columns = ref([])
const rows = ref([])
const loading = ref(false)

const loadActivities = async () => {
  loading.value = true
  try {
    const result = await fetchActivities(groupBy.value)
    columns.value = result.columns
    rows.value = result.rows
  } catch (error) {
    $q.notify({ type: 'negative', message: 'Impossibile caricare le attività' })
  } finally {
    loading.value = false
  }
}


watch(groupBy, loadActivities, { immediate: true })
</script>

<style scoped>
.page-container {
  max-width: 1040px;
  margin: 0 auto;
  padding: 48px 24px;
}

.page-header {
  margin-bottom: 28px;
}

.content-card {
  border: 1px solid #eceef3;
  border-radius: 12px;
  overflow: hidden;
}
</style>
